      * Part of source :
      * http://www.cedix.de/Literature/Textbooks/Cobol/CicsCobPrimer.pdf
       01    DFHBMSCA.
          02  DFHBMPEM  PIC X VALUE X'40'. *> Printer end-of-message
          02  DFHBMPNL  PIC X VALUE X'40'. *> Printer new-line
          02  DFHBMPFF  PIC X. *> Printer form feed
          02  DFHBMPCR  PIC X. *> Printer carriage return
          02  DFHBMASK  PIC X VALUE X'F0'. *> Autoskip
          02  DFHBMUNP  PIC X VALUE X'40'. *> Unprotected
          02  DFHBMUNN  PIC X VALUE X'50'. *> Unprotected and numeric
          02  DFHBMPRO  PIC X VALUE X'60'. *> Protected
          02  DFHBMBRY  PIC X VALUE X'C9'. *> Bright
          02  DFHBMDAR  PIC X VALUE X'4C'. *> Dark
          02  DFHBMFSE  PIC X VALUE X'C1'. *> MDT set
          02  DFHBMPRF  PIC X VALUE X'61'. *> Protected and MDT set
          02  DFHBMASF  PIC X VALUE X'F1'. *> Autoskip and MDT set
          02  DFHBMASB  PIC X VALUE X'F8'. *> Autoskip and bright
          02  DFHBMPSO  PIC X VALUE X'0E'. *> shift-out.
          02  DFHBMPSI  PIC X VALUE X'0F'. *> shift-in.
          02  DFHBMEOF  PIC X. *> Field erased
          02  DFHBMCUR  PIC X. *> Field containing cursor flagged
          02  DFHBMEC   PIC X. *> Erased field containing cursor (COBOL only)
          02  DFHBMFLG  PIC X. *> Flags (COBOL only)
          02  DFHBMDET  PIC X. *> Field detected
          02  DFHSA     PIC X. *> Set attribute (SA) order
          02  DFHERROR  PIC X. *> Error code
          02  DFHCOLOR  PIC X. *> Color
          02  DFHPS     PIC X. *> Programmed symbols
          02  DFHHLT    PIC X. *> Highlight
          02  DFH3270   PIC X. *> Base 3270 field attribute
          02  DFHVAL    PIC X. *> Validation
          02  DFHOUTLN  PIC X. *> Field outlining attribute code
          02  DFHBKTRN  PIC X. *> Background transparency attribute code
          02  DFHALL    PIC X. *> Reset all to defaults
          02  DFHDFT    PIC X. *> Default
          02  DFHDFCOL  PIC X VALUE X'00'. *> Default color
          02  DFHBLUE   PIC X VALUE X'F1'. *> Blue
          02  DFHRED    PIC X VALUE X'F2'. *> Red
          02  DFHPINK   PIC X VALUE X'F3'. *> Pink
          02  DFHGREEN  PIC X VALUE X'F4'. *> Green
          02  DFHTURQ   PIC X VALUE X'F5'. *> Turquoise
          02  DFHYELLO  PIC X VALUE X'F6'. *> Yellow
          02  DFHNEUTR  PIC X VALUE X'F7'. *> Neutral
          02  DFHBASE   PIC X. *> Base programmed symbols
          02  DFHDFHI   PIC X VALUE X'00'. *> Normal
          02  DFHBLINK  PIC X VALUE X'F1'. *> Blink
          02  DFHREVRS  PIC X VALUE X'F2'. *> Reverse video
          02  DFHUNDLN  PIC X VALUE X'F3'. *> Underscore
          02  DFHMFIL   PIC X. *> Mandatory fill
          02  DFHMENT   PIC X. *> Mandatory enter
          02  DFHMFE    PIC X. *> Mandatory fill and mandatory enter
          02  DFHMT     PIC X. *> Trigger
          02  DFHMFT    PIC X. *> Mandatory fill and trigger
          02  DFHMET    PIC X. *> Mandatory enter and trigger
          02  DFHMFET   PIC X. *> Mandatory fill and mandatory enter and trigger
          02  DFHUNNOD  PIC X VALUE X'4D'. *> Unprotected, nondisplay, nonprint, nondetectable, MDT
          02  DFHUNIMD  PIC X VALUE X'C9'. *> Unprotected, intensify, light-pen detectable, MDT
          02  DFHUNNUM  PIC X VALUE X'D1'. *> Unprotected, numeric, MDT
          02  DFHUNNUB  PIC X VALUE X'D8'. *> Unprotected, numeric, intensify, light-pen detectable
          02  DFHUNINT  PIC X VALUE X'D9'. *> Unprotected, numeric, intensify, light-pen detectable, MDT
          02  DFHUNNON  PIC X VALUE X'5D'. *> Unprotected, numeric, nondisplay, nonprint, nondetectable, MDT
          02  DFHPROTI  PIC X VALUE X'E8'. *> Protected, intensify, light-pen detectable
          02  DFHPROTN  PIC X VALUE X'6C'. *> Protected, nondisplay, nonprint, nondetectable
          02  DFHDFFR   PIC X. *> Default outline
          02  DFHUNDER  PIC X. *> Underline
          02  DFHRIGHT  PIC X. *> Right vertical line
          02  DFHOVER   PIC X. *> Overline
          02  DFHLEFT   PIC X. *> Left vertical line
          02  DFHBOX    PIC X. *> Underline and right vertical and overline and left vertical
          02  DFHSOSI   PIC X. *> SOSI=yes
          02  DFHTRANS  PIC X. *> Background transparency
          02  DFHOPAQ   PIC X. *> No background transparency
