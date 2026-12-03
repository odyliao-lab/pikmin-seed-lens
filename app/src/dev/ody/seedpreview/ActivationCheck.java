package dev.ody.seedpreview;

import java.util.List;

/** Closed categories for checks before the native loader. */
enum ActivationCheck {
    CHECK_FEATURES_OFF("目前未選擇要套用的功能。"),
    CHECK_CONFIRMATION("等待首次套用同意。"),
    CHECK_CONTROL_CENTER("已偵測到控制中心，請使用未安裝控制中心的獨立模擬器。"),
    CHECK_ENVIRONMENT("遊戲或 Android 環境尚未通過相容性檢查。"),
    CHECK_SETTINGS_SYNC("功能設定同步失敗。請先檢查 Root。"),
    CHECK_WATCHER_START("等待遊戲的背景服務啟動失敗。請回工具頁再開啟遊戲。"),
    CHECK_ROOT_OR_SESSION("無法核對 Root 或遊戲程序。請先檢查 Root。"),
    CHECK_WAIT_GAME("尚未找到遊戲程序。請開啟遊戲。"),
    CHECK_WAIT_STARTUP("等待遊戲啟動完成。請先留在遊戲內。"),
    CHECK_WAIT_FOREGROUND("等待遊戲進入前景並完成初始化。"),
    CHECK_RESTART("這次載入結果未確認。請正常重開遊戲。"),
    CHECK_UPDATE_BUSY("更新或其他操作尚未完成。請等候或取消更新。");

    final String message;
    ActivationCheck(String message){this.message=message;}

    static String latest(List<String> events){
        for(int i=events.size()-1;i>=0;i--){
            String event=events.get(i);
            if(event.startsWith("CHECK_")||event.startsWith("ENABLE_"))return event;
        }
        return "";
    }

    static String summary(List<String> events){
        String event=latest(events);
        for(ActivationCheck check:values())if(check.name().equals(event))return check.message;
        switch(event){
            case "ENABLE_BEGIN":return "正在核對並準備載入。";
            case "ENABLE_ON":return "已確認啟用，顯示效果依遊戲畫面回報。";
            case "ENABLE_WAITING":return "等待遊戲畫面回報。";
            case "ENABLE_OFF":return "顯示未啟用。";
            case "ENABLE_UNSUPPORTED":return CHECK_ENVIRONMENT.message;
            case "ENABLE_UNKNOWN":case "ENABLE_UNCERTAIN":case "ENABLE_RESTART_REQUIRED":
                return CHECK_RESTART.message;
            case "ENABLE_REFUSED":case "ENABLE_UNVERIFIED":
                return "載入核對未通過。可預覽問題回報查看分類。";
            default:return "尚未記錄啟用檢查。請選擇功能並開啟遊戲後，再查看結果。";
        }
    }
}
