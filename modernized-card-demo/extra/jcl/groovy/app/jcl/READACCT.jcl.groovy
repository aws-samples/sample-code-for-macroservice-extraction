// Import
import com.netfective.bluage.gapwalk.rt.provider.ScriptRegistry
import com.netfective.bluage.gapwalk.rt.call.MainProgramRunner
import com.netfective.bluage.gapwalk.io.support.FileConfigurationUtils
import com.netfective.bluage.gapwalk.rt.job.support.DefaultJobContext
import com.netfective.bluage.gapwalk.rt.utils.GroovyUtils
import com.netfective.bluage.gapwalk.rt.io.support.FileConfiguration
import com.netfective.bluage.gapwalk.rt.shared.AbendException
import com.netfective.bluage.gapwalk.rt.call.exception.GroovyExecutionException
// Variables
mpr = applicationContext.getBean("com.netfective.bluage.gapwalk.rt.call.ExecutionController", MainProgramRunner.class)
TreeMap mapTransfo = [:]
Map params = ["MapTransfo":mapTransfo]
// Execute job with utility functions
Binding binding = new Binding()
binding.setVariable("jobContext", jobContext)
def shell = new GroovyShell(binding).parse(ScriptRegistry.getScript("functions"))
//*********************************************************************
//*                             JOB                                   *
//*********************************************************************
shell.with {
	def jobName = "READACCT"
	mpr.setJobContext(jobContext)
	displayStartJob(jobName)
	Map programResults = jobContext.getProgramResults().clone()
	def lastProgramResult
	//*****************************************************************
	// Copyright Amazon.com, Inc. or its affiliates.
	// All Rights Reserved.
	//
	// Licensed under the Apache License, Version 2.0 (the "License").
	// You may not use this file except in compliance with the License.
	// You may obtain a copy of the License at
	//
	//    http://www.apache.org/licenses/LICENSE-2.0
	//
	// Unless required by applicable law or agreed to in writing,
	// software distributed under the License is distributed on an
	// "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
	// either express or implied. See the License for the specific
	// language governing permissions and limitations under the License
	//*****************************************************************
	// *******************************************************************
	// PRE DELETE STEP
	// *******************************************************************
	lastProgramResult = stepPREDEL(shell, params, programResults)
	// *******************************************************************
	// RUN THE PROGRAM THAT READS THE ACCOUNT MASTER VSAM FILE
	// *******************************************************************
	lastProgramResult = stepSTEP05(shell, params, programResults)
	displayEndJob(jobName)
	return programResults.get("GroovyExecutionResult")
}
//*********************************************************************
//*                            STEPS                                  *
//*********************************************************************
// STEP PREDEL - PGM - IEFBR14****************************************************
def stepPREDEL(Object shell, Map params, Map programResults){
	shell.with {
		if (checkValidProgramResults(programResults)) {
			return execStep("PREDEL", "IEFBR14", programResults, {
				mpr
					.withFileConfigurations(new FileConfigurationUtils()
						.withJobContext(jobContext)
						.bluesam("DD01")
						.dataset("AWS.M2.CARDDEMO.ACCTDATA.PSCOMP")
						.disposition("MOD")
						.normalTermination("DELETE")
						.abnormalTermination("DELETE")
						.build()
						.bluesam("DD02")
						.dataset("AWS.M2.CARDDEMO.ACCTDATA.ARRYPS")
						.disposition("MOD")
						.normalTermination("DELETE")
						.abnormalTermination("DELETE")
						.build()
						.bluesam("DD03")
						.dataset("AWS.M2.CARDDEMO.ACCTDATA.VBPS")
						.disposition("MOD")
						.normalTermination("DELETE")
						.abnormalTermination("DELETE")
						.build()
						.getFileConfigurations())
					.withParameters(params)
					.runProgram("IEFBR14")
				})
		}
	}
}
// STEP STEP05 - PGM - CBACT01C***************************************************
def stepSTEP05(Object shell, Map params, Map programResults){
	shell.with {
		if (checkValidProgramResults(programResults)) {
			return execStep("STEP05", "CBACT01C", programResults, {
				mpr
					.withFileConfigurations(new FileConfigurationUtils()
						.withJobContext(jobContext)
						.bluesam("STEPLIB")
						.dataset("AWS.M2.CARDDEMO.LOADLIB")
						.disposition("SHR")
						.build()
						.bluesam("ACCTFILE")
						.dataset("AWS.M2.CARDDEMO.ACCTDATA.VSAM.KSDS")
						.disposition("SHR")
						.build()
						.bluesam("OUTFILE")
						.dataset("AWS.M2.CARDDEMO.ACCTDATA.PSCOMP")
						.disposition("NEW")
						.normalTermination("CATLG")
						.abnormalTermination("DELETE")
						.build()
						.bluesam("ARRYFILE")
						.dataset("AWS.M2.CARDDEMO.ACCTDATA.ARRYPS")
						.disposition("NEW")
						.normalTermination("CATLG")
						.abnormalTermination("DELETE")
						.build()
						.bluesam("VBRCFILE")
						.dataset("AWS.M2.CARDDEMO.ACCTDATA.VBPS")
						.bdw(true)
						.rdw(true)
						.disposition("NEW")
						.normalTermination("CATLG")
						.abnormalTermination("DELETE")
						.build()
						.systemOut("SYSOUT")
						.output("*")
						.build()
						.systemOut("SYSPRINT")
						.output("*")
						.build()
						.getFileConfigurations())
					.withParameters(params)
					.runProgram("CBACT01C")
				})
		}
	}
}
