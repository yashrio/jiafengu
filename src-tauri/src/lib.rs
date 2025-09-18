// Learn more about Tauri commands at https://tauri.app/develop/calling-rust/
use tauri::Manager;

#[tauri::command]
fn greet(name: &str) -> String {
    println!("[RUST] Greet function called with name: {}", name);
    let greeting = format!("Hello, {}! You've been greeted from Rust!", name);
    println!("[RUST] Greeting response: {}", greeting);
    greeting
}

#[cfg_attr(mobile, tauri::mobile_entry_point)]
pub fn run() {
    println!("[RUST] Tauri application starting...");

    tauri::Builder::default()
        .setup(|app| {
            #[cfg(debug_assertions)] // 仅在调试构建时包含此代码
            {
                if let Some(window) = app.get_webview_window("main") {
                    window.open_devtools();
                    window.close_devtools();
                }
            }
            Ok(())
        })
        .plugin(tauri_plugin_opener::init())
        .invoke_handler(tauri::generate_handler![greet])
        .run(tauri::generate_context!())
        .expect("[RUST] error while running tauri application")
}
