use std::ffi::c_void;

#[no_mangle]
pub extern "system" fn Java_com_example_rustapp_MainActivity_nativeAdd(
    _env: *mut c_void,
    _this: *mut c_void,
    a: i32,
    b: i32,
) -> i32 {
    a + b
}
