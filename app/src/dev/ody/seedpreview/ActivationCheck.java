package dev.ody.seedpreview;

import java.util.List;
import java.util.StringJoiner;

/** Closed categories for checks before the native loader. */
enum ActivationCheck {
    CHECK_FEATURES_OFF("目前未選擇要套用的功能。"),
    CHECK_CONFIRMATION("等待首次套用同意。"),
    CHECK_CONTROL_CENTER("已偵測到控制中心，請使用未安裝控制中心的獨立模擬器。"),
    CHECK_ENVIRONMENT("遊戲或 Android 環境尚未通過相容性檢查。"),
    CHECK_SETTINGS_SYNC("功能設定同步失敗。請先檢查 Root。"),
    CHECK_WATCHER_START("等待遊戲的背景服務啟動失敗。請回工具頁再開啟遊戲。"),
    CHECK_ROOT_OR_SESSION("無法核對 Root 或遊戲程序。請先檢查 Root。"),
    CHECK_WAIT_GAME("尚未取得可核對的遊戲程序。請確認遊戲已開啟。"),
    CHECK_WAIT_STARTUP("等待遊戲啟動完成。請先留在遊戲內。"),
    CHECK_WAIT_FOREGROUND("等待遊戲進入前景並完成初始化。"),
    CHECK_RESTART("這次載入結果未確認。請正常重開遊戲。"),
    CHECK_UPDATE_BUSY("更新或其他操作尚未完成。請等候或取消更新。"),
    CHECK_GAME_SESSION_CHANGED("遊戲程序在核對途中已更換，等待下一次檢查。", CHECK_ROOT_OR_SESSION),
    CHECK_GAME_INITIALIZING("遊戲程序仍在初始化。請留在遊戲主畫面。", CHECK_WAIT_FOREGROUND),
    CHECK_FOREGROUND_UNAVAILABLE("無法取得可核對的遊戲前景狀態。", CHECK_WAIT_FOREGROUND),
    CHECK_FOREGROUND_NOT_GAME("前景判定尚未確認遊戲在主畫面。", CHECK_WAIT_FOREGROUND),
    CHECK_ROOT_PROMPT_FOREGROUND("請完成 MuMu 的 Root 授權，再回到遊戲。", CHECK_WAIT_FOREGROUND),
    CHECK_LENS_FOREGROUND("請回到遊戲，並留在遊戲主畫面。", CHECK_WAIT_FOREGROUND),
    CHECK_SYSTEM_FOREGROUND("偵測到 Android 系統視窗。請處理視窗後回到遊戲。", CHECK_WAIT_FOREGROUND),
    CHECK_GAME_QUERY_FAILED("遊戲就緒查詢未完成。", CHECK_ROOT_OR_SESSION);

    final String message;
    private final ActivationCheck legacy;
    ActivationCheck(String message){this(message,null);}
    ActivationCheck(String message,ActivationCheck legacy){this.message=message;this.legacy=legacy;}

    static String uploadEvent(String event){
        for(ActivationCheck check:values()){
            if(check.name().equals(event)&&check.legacy!=null)return check.legacy.name();
        }
        return event;
    }

    static String readinessHistory(List<String> events){
        StringJoiner history=new StringJoiner(" → ");
        for(String event:events){
            if(CHECK_WAIT_GAME.name().equals(event)||CHECK_WAIT_STARTUP.name().equals(event)
                    ||CHECK_WAIT_FOREGROUND.name().equals(event)||!event.equals(uploadEvent(event))){
                history.add(event);
            }
        }
        return history.toString();
    }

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
