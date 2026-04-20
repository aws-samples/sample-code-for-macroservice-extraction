import threading

def timeout_handler(func, args, timeout):
    result: list[Exception | object] = [TimeoutError("Function call timed out")]
    def target():
        try:
            result[0] = func(*args)
        except Exception as e:
            result[0] = e

    thread = threading.Thread(target=target)
    thread.start()
    thread.join(timeout)
    if thread.is_alive():
        thread.join()
        raise TimeoutError("Function call timed out")
    if isinstance(result[0], Exception):
        raise result[0]
