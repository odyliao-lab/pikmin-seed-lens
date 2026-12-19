# 驗證分層

## 2026-12-19 · 0.22.0／code70 · 遊戲159.5

原簽章APK SHA-256 `8ef925ba37f3e7b51042a02b029e0d72479fdba692114c7038bba162aa068132`，27,342,456 bytes。精確來源檢查核對7個ELF、65個完整方法、7個文字veneer、13個共用類別、2個詳情及5個庫存布局；175個破壞案例遭拒。19個來源parser、103個相容檢查、顯示接線與原簽章完整建置通過；10個純C++政策在WSL Linux實際執行通過。[來源及布局](GAME1595.md)。

沿用API32／x86_64／libnb隔離機，原Game159.1及Lens69完整APK、App偏好另行備份，正常覆蓋至官方159.5及原簽Lens70。UID10042保留，實裝APK雜湊與原件相同，沒有清資料或操作生產掃描器。

| 項目 | 本輪實際結果 |
|---|---|
| 花苗清單 | 同PID及code70新鮮回報；咖啡杯、零食、三葉草名稱與開圖／持有／育苗統計可見。 |
| 成年皮克敏 | 同程序顯示咖啡杯裝飾及蕾態副標。 |
| 精華／花瓣 | 已開啟花瓣列表，原生仍為waiting-cards，未驗得對照文字；不能以普通遊戲數字當功能通過。 |
| 探險／GPS | 探險清單為空，詳情文字及剪貼簿缺樣本待驗，GPS保持OFF。 |
| 關閉還原 | 原介面關閉全部，五項意願及13份控制開關均OFF，與原五項意願一致；同PID文字還原未完成，不稱通過。 |

短測後遊戲原生崩潰，堆疊包含`libAkSoundEngine.so`及`libaaudio.so/AAudioStream_getBufferCapacityInFrames`。Lens正常force-stop、控制全OFF後，單獨冷啟動Game仍在相同音效路徑崩潰；不能據此認定為顯示profile錯誤，也不把尚未完成項目升格通過。沒有改遊戲音效庫、Root／NativeBridge守門或模擬器設定來避開問題。最終兩個App停止、隔離機恢復原先關機狀態，原資料及備份保留。原始堆疊、畫面、偏好只留本機。

### 同日補驗：原APK、乾淨啟動

正常重啟同一隔離機，沒有改音效設定、遊戲或守門。沿原App同意及開啟遊戲流程，在新PID8656取得159.5、code70及相同start的新鮮回報；以下均使用上方同一原簽APK，沒有重建或替換交付檔。

| 項目 | 補驗結果 |
|---|---|
| 花苗ON／OFF | 咖啡杯、零食、三葉草及開圖／持有／育苗統計可見；同PID關閉後回原白色／黃色花苗名稱，附加統計移除。 |
| 成年ON／OFF | 咖啡杯及蕾態副標可見；同PID關閉後回原名稱，副標移除。 |
| 精華／花瓣ON／OFF | 從哨子頁的精華數量入口開啟精華清單，普通精華59／100／100／25保持；花瓣140／180／107／10加上容量300及剩餘160／120／193／290，特殊花種零值亦可見。關閉後同PID回原單一花瓣數量，沒有餵食、收瓣或種花。 |
| 原生回報 | 花苗、成年裝飾及精華庫存均先ready／1、後ready／0，PID8656及code70一致；沒有以新程序補舊程序的OFF。 |

先前音效崩潰保留為已觀察限制，這次乾淨啟動短測未重現，不宣稱根因已修復或耐久通過。App回到背景時仍可能因回報過期保留等待核對，不能把原生顯示還原誤稱所有App狀態已轉綠。原五項意願保持OFF，原件及私有證據保留。

本輪沒有完成API35、真實探險詳情／GPS或耐久；舊159.1結果維持歷史範圍。

## 2026-12-09 · 0.21.0／code69 · 遊戲 159.1

沿用隔離 MuMu Android 12／API32（index4）與 Android 15／API35（index5），兩台皆為 x86_64、libnb.so，安裝前確認只有透視鏡，沒有控制中心套件。Android 15 經 Google Play 更新至 159.1／1796101194，原簽章完整 APK 經核對後用於 Android 12 更新。兩台原簽章 0.21.0 實裝 SHA-256 均為 `29169c85d6cc1a8c9e263d18d1788884e124dc845a6d70a73291864140333273`。

| 項目 | 兩台的裝置結果 |
|---|---|
| 花苗清單 | 白色花苗顯示三葉草及廚師帽款式，黃色顯示零食款式，開圖／持有統計可見。 |
| 成年皮克敏 | 咖啡杯等裝飾、待取得裝飾與葉態副標可見。 |
| 精華／花瓣 | 顯示普通花瓣 0、84、10、0／300 及剩餘容量。 |
| 關閉還原 | 同一遊戲程序下，花苗還原原名稱、成年副標移除，花瓣還原原數量。測試結束五個開關皆關閉。 |
| 探險／GPS | Android 15 的探險清單為空，缺可用詳情樣本，探險文字與實際 GPS 複製待驗。 |

原簽章建置、主機控制器與通知測試通過，更新後相容性 93 項及來源檢查 19 項通過。新版本 11 個入口、完整 ELF 與 metadata 以及布局已核對，25 個破壞案例遭拒。兩台均由工具頁正常開啟遊戲後載入。再次重開綁定、長時間穩定性及其他缺樣本功能待驗。

## 2026-12-07 · 0.20.3／code68 · Root 核對與冷啟動提示

主機的 128 項診斷、122 項控制器及 16 項通知測試通過。合成回報也通過 Sites 與 Python 的既有格式核對。前景分類、程序身分更換、同一次等待的計時與載入守門由主機測試覆蓋。

在竹北隔離 MuMu Android 12／API32、遊戲 159.0（1795997729）覆蓋安裝原簽章 APK，確認工具頁開啟遊戲、背景通知「約剩 87 秒」、回到工具頁後的倒數與本機等待摘要。測試於 90 秒載入門檻前結束，關閉已確認。登入後遊戲畫面、實際程序更換及 Android 15 裝置待驗。實裝 SHA-256 為 `c68d8899125d71b3b7c0394b675f0179fec66eed5694fedb48ace9a9f020d77f`。

## 2026-12-06 · 0.20.2／code67 · 就緒診斷

主機的 109 項診斷測試及 106 項控制器測試通過。就緒分類的負例包括程序未取得、程序更換、初始化、前景資訊缺失、前景判定未通過和查詢失敗，均未開始載入。合成報告的相容上傳格式已由 Sites 與 Python 接收端核對。

原簽章 APK 已完成版本、原生封裝、對齊與簽章驗證，憑證指紋與 0.20.1 相符。SHA-256 為 `43a3af8da02e3b806d458c2bb899cb6f06384da347003971a0ba7a3c35dc1b79`。Android 12／15 裝置驗證待完成。

## 2026-12-03 · 0.20.1／code66 · 啟用診斷

主機建置、診斷與更新政策測試、控制器測試及兩個回報解析端的合成資料測試通過。正式回報站接受含新增啟用事件的 App 合成回報，回傳 HTTP 201，收據編號與送出內容相符。

原簽章 APK 的封裝與簽章驗證通過，SHA-256 為 `7fc57ddf0d42b62e190be4ac23298c9a83d9d36c8c33545ed4e863e88942e027`。本版驗證範圍為主機與正式回報站。MuMu Android 12 與 15 的遊戲 159.0 裝置驗證見下方 0.20.0 紀錄。

## 2026-12-02 · 0.20.0／code65 · 遊戲 159.0 · MuMu Android 12 與 15

沿用既有 `SeedLens-Isolated-A12`（API32）與 `SeedLens-Isolated-A15`（API35），兩台皆為 x86_64、libnb.so。API32 移除已安裝的控制中心 MuMu 版。API35 原本無控制中心。透視鏡安裝前逐台核對兩個已知控制中心套件均未安裝。兩台的遊戲 159.0／1795997729 來自 Google Play，base 與 ARM64 split 的 SHA-256 均相同，依序為 `988a2e13b0ecf91b7d7406685fd70123f42f9c3f25558c99654abcb3f53fda57`、`6e989d3c4d4d32cfad7b666ee29142554742f285c949424b6d3e0164333f052e`。

兩台均安裝原簽章 0.20.0／65，實裝 APK SHA-256 為 `4492c102b67144f325ffeb94e9fb2bfdb6449cb84d312436898733c6a8e4892b`。自我診斷在兩台均核對到 Root、遊戲版碼及內建檔案；API35 的 0.19.0 對同一遊戲版本曾顯示未精確配對。

| 項目 | Android 12（API32）與 Android 15（API35）裝置結果 |
|---|---|
| 花苗 | 清單顯示金苗種類、開圖與持有統計。進行中的咖啡杯金苗從原「39／100 步」顯示「剩 61 步」，關閉後回到原文字。 |
| 成年皮克敏 | 清單顯示裝飾、待取得裝飾及花態副標，關閉後副標移除。 |
| 探險 | 蘋果及紅、藍花苗顯示待派期限。紅色花苗詳情顯示瓶蓋款式。關閉後列表還原原名及地點。 |
| 精華／花瓣 | 白、黃、紅、藍花瓣顯示 0、84、10、0／300 與剩餘容量，原精華數量維持。關閉後還原原花瓣數量。 |
| GPS | 分別開啟紅色及藍色花苗詳情，兩台均回報成功複製 2 次。Android AppOps 讀寫時間對應兩次操作。關閉 GPS 再滑回紅色花苗，剪貼簿讀寫時間未更新。 |
| 重開自動套用 | 兩台保留花苗選擇，正常重開取得新遊戲 PID。在 API32 觀察到啟動等待提示，約第 100 秒開始載入，重開列表後花苗副標出現。API35 開啟花苗清單即可核對新程序的副標。 |

離線來源核對五個精確 ELF、43 個完整入口、5 個文字入口轉接、13 個共用類別、2 個探險詳情布局及 3 組庫存布局，拒絕 117 個破壞案例。原簽章與 APK 封裝檢查通過。[版本設定](GAME_PROFILES.md)

## 2026-11-30 · 0.19.2／code64 · 遊戲 158.1 · MuMu Android 12

在隔離 MuMu API32、x86_64、libnb.so，以原簽章覆蓋安裝 0.19.2，保留 App UID 及選擇。遊戲為 158.1／1795053102，已裝遊戲 base APK 與 ARM64 split 的 SHA-256 符合原件。實裝透視鏡與簽署產物的 SHA-256 均為 `e5fa691237a7deb3496946b2298f524ac55917f3e5bbe4297787db6e876c84f9`。

| 項目 | 裝置結果 |
|---|---|
| 控制中心衝突 | 逐一安裝兩個套件名稱的無程式碼測試替身。0.19.0 的工具頁會阻擋，診斷仍引導套用。0.19.2 兩頁一致提示使用獨立模擬器，診斷維持 Root、遊戲版本與內建檔案各自通過。測試替身已移除。 |
| 自動套用 | 0.19.0 兩次冷啟動均在前 13 秒開始載入，結果未確認。啟動完成後，使用內部候選 0.19.1 的對照載入成功。0.19.2 兩次冷啟動均先進入主畫面，等待期間沒有載入紀錄，約 94、95 秒開始套用。兩次都保留各自的遊戲 PID 並顯示花苗資訊。 |
| 花苗與成年皮克敏 | 花苗清單顯示金苗種類及開圖／持有狀態。成年清單顯示待取得裝飾、已取得裝飾和葉態。關閉後，兩頁還原原顯示。 |
| 探險 | 蘋果、紅色與藍色花苗三筆未派出卡片皆顯示「待派·3天到期」。啟用後重開列表使卡片更新，關閉後同三筆還原原地點。 |
| 精華／花瓣 | 四種普通精華原數量維持，對應白、黃、紅、藍花瓣為 97、20、10、0／300。關閉後回到原花瓣數量顯示。 |
| GPS | 開啟未派出的紅色花苗並滑至藍色花苗，App 回報同程序複製成功 2 次，Android AppOps 記錄兩次剪貼簿操作。關閉後滑回紅色花苗，讀寫時間未更新。 |

本輪涵蓋清單、待派探險、GPS、冷啟動及關閉還原。兩盆已成熟，進行中育苗的剩餘步數、其他探險狀態和長時間穩定性仍待對應樣本。主機相容、控制器、診斷隱私、APK 封裝與簽章檢查均通過。

## 2026-11-30：0.19.0／code62、遊戲 158.1、MuMu Android 15

`SeedLens-Isolated-A15`（API35、x86_64、libnb.so）由 Google Play 升至 158.1／1795053102，遊戲 UID 保留。舊透視鏡 0.18.1 顯示版本不支援。以原簽章覆蓋安裝 0.19.0 後，透視鏡 UID 及五個開關的關閉設定保留。實裝 APK 的 SHA-256 與建置檔一致，為 `05b2b718d33d34262746fa927c28ebf5768a313ae6c817077da423fc251392ab`。App 診斷核對到 158.1、精確版本代碼及 Root。

| 項目 | 裝置結果 |
|---|---|
| 花苗 | 地圖與盆栽清單顯示「待 45」「待 38」，地圖捲出後返回仍可完整閱讀。育苗詳情由原 66／100 步顯示為「剩 34 步」。 |
| 成年皮克敏 | 清單顯示裝飾副標及葉態，包含待取得與已裝飾的樣本。 |
| 精華／花瓣 | 白、黃、紅、藍花瓣分別顯示 97、20、10、0／300，剩餘 203、280、290、300。精華數量分別為 200、164、78、20。 |
| 關閉與重開 | 重開遊戲後新程序沿用已選功能，進入庫存即可看到精華／花瓣對照。同一新程序比對花苗、成年清單和精華庫存的開啟與原始顯示。驗證後五個開關皆關閉。 |
| 探險資訊 | 首輪只有兩筆點擊即領取的已完成水果，確認探險開關可啟用。待派期限等資訊顯示尚待單獨驗證。 |
| GPS 複製 | 使用者提供未派出的紅色花苗、藍色花苗和蘋果。同一程序單獨開啟 GPS，三筆詳情均寫入剪貼簿並讀回一致。紅苗首次成功為 1 次，滑至藍苗為 2 次。OFF 後滑回紅苗，Android AppOps 的剪貼簿寫入和讀取時間均未變。重新開啟後紅苗累計 3 次，滑至蘋果累計 4 次，停留同一張蘋果卡未重複複製。完成後恢復五個開關為關閉。 |

第一次從地圖返回後開啟哨子，畫面停在空白，程序仍存在。重開後可從主畫面經哨子進入精華庫存，完成開關與還原比對。空白畫面的成因未確認。

離線來源複核證明 158.1 的 ELF 和 metadata 與 158.0 相同。32 個完整入口、4 個文字入口轉接、14 個共用類別、2 組庫存欄位配置及 80 個拒絕案例通過。JVM、原生顯示及 GPS 策略、雙 ABI 建置、APK 內容與簽章檢查通過。[版本設定](GAME_PROFILES.md)

## 2026-11-25：0.18.0／0.18.1、遊戲 158.0

2026-11-25 的 0.18.0／code60 加入 158.0（1794902053）即時顯示設定。四版來源查核涵蓋 32 個完整入口、4 個文字入口轉接、14 個共用類別及 2 組庫存欄位配置，80 個刻意改壞的案例均被拒絕。主機 JVM 回歸、雙 ABI 載入器、ARM64 渲染器與 APK 封裝檢查通過。[版本設定與離線查核](GAME_PROFILES.md)

同日於 `SeedLens-Isolated-A15`（API35、x86_64、libnb.so）以既有簽章從 0.15.3 覆蓋安裝 0.18.0，再升至 0.18.1／code61，App UID 及五個開關的關閉設定保留。0.18.0 實測花苗兩位數副標可能擠到原步數，0.18.1 已在地圖和盆栽清單重驗，「待 45」及「待 38」均完整顯示。另確認育苗詳情可顯示剩餘步數，成年清單可顯示葉態與裝飾副標。

0.18.1 正常重開後，新程序在未重新設定開關的情況下套用精華／花瓣對照。普通精華維持 200，原 97 瓣顯示為 97／300、剩餘 203，另核對黃色 20／300、紅色 10／300 和藍色 0／300。按「關閉全部」後，同一程序的花苗、成年清單和精華改回原顯示，五個開關回到關閉。

0.18.1 APK SHA-256 為 `b17e0c95f335553feb8310015c54fb590e42cad7eac0ddcdee5cd323e8bd74b5`。158.0 的清單僅有蘑菇及兩筆可直接領取的已完成水果，未有可開啟詳情的未派出水果或花苗。探險有程序回報，實際詳情顯示與 GPS 讀回仍待樣本。既有實測結果依原 APK 和遊戲版本適用。

2026-11-13 追加：同一 MuMu API32 隔離機由 0.15.1／55 覆蓋升級至公開原件 **0.15.3／57**，簽章及實裝 SHA 相符，App UID 與三份偏好設定檔保留。新版完成 App 內診斷預覽、同意、直接上傳，正式後台同編號收件／查看與下載核對通過，原有事件歷史一致。此為覆蓋升級與上傳實測，未重跑 App 內更新或遊戲功能。[完整流程與界線](SITES_PRODUCTION_20261112.md)。

2026-11-13：MuMu 內建12.0（實際Android12L／API32、x86_64），沿用已安裝的透視鏡 **0.15.1／code55**，完成診斷預覽、勾選同意、Email 空白的 App 直接上傳；正式後台能查看同編號報告，下載 JSON 與版本／平台欄位相符。本次不是 API32＋0.15.3／57，也未重跑遊戲或 Root 載入。[版本差異、流程與界線](SITES_PRODUCTION_20261112.md)。

2026-11-12：Sites 第 3 版已由專用來源部署成功；正式網頁回報、產品 JVM 傳送、站長後台與下載隱私分項通過。另以隔離 MuMu API35 的已安裝透視鏡 0.15.3／57，實際完成預覽、同意、App 直傳，並在正式後台核對同一編號及下載內容。未重跑遊戲載入／顯示，不擴大相容資格；正式已登入非站長隔離等缺口保留。[部署、矩陣與驗收界線](SITES_PRODUCTION_20261112.md)。

2026-11-12：0.15.3原簽章已測APK已發布，匿名SHA與原件一致；裝置驗收界線不變。[發布紀錄](RELEASE_0153.md)。

安裝修正：原簽章0.15.2→0.15.3在MuMu API35通過系統確認、取消、重開重試、完成升級與設定／歷史保存；安裝後SHA256吻合。使用明確標示的App私有測試快取，沒有把尚未發布包當成公開下載成功；公開索引仍0.15.1。[47項主機回歸與實測](API35_INSTALLER_FIX.md)。

發布後追加：官方0.14.2→0.15.1的 App 內更新在 MuMu API32 通過；API35 能查詢／下載／核對，但 Android 15 阻擋安裝回呼，未出現確認視窗，已取消並保留原設定。0.15.1仍沿用同一安裝回呼實作，尚需修正。[實測流程與界線](UPDATE_0142_TO_0151.md)。

0.15.1 原簽章 APK 已在隔離 MuMu 12.0（實際API32）／15.0（API35）＋精確遊戲157.0驗證待種花苗ON、背景通知狀態與通知關閉還原；API35通知拒權不阻擋功能。0.15.0另實測真實更新失敗、快取保留、5分鐘退避、App重開與連線恢復。修正通知回報讀取被monitor阻擋的問題，16項通知主機回歸及CI通過。[完整矩陣、版本差異與待驗界線](VALIDATION_0151_MUMU.md)。以下0.15.0四段為初期離線紀錄，裝置結果以上述文件為準；未發布、不擴大平台資格。

0.15.0 完整 unsigned candidate 建置通過：雙ABI載入器、renderer、JVM、dex與APK封裝／digest；未安裝或執行Android native測試，沒有新增裝置資格。候選不可交付，[雜湊與界線](SETUP_NOTIFICATIONS_UPDATES.md)。

0.15.0 更新：58項更新policy／封裝守門、38項實際updater主機替身案例通過；真實網路失敗、Android程序重開與安裝流程未驗。不改公開索引或既有裝置資格。[本批結果](SETUP_NOTIFICATIONS_UPDATES.md)。

0.15.0 通知：實際service/controller的12項主機替身驗證與原80項控制器回歸通過；OS通知權限、抽屜操作、背景生命週期與遊戲OFF仍待隔離裝置實測。[詳細界線](SETUP_NOTIFICATIONS_UPDATES.md)。

0.15.0 開發：首次使用檢查、Root 命名空間特定提示與原上傳契約的66項主機案例、Android Java編譯通過；尚未裝置驗收、不新增相容資格。[本批分項結果](SETUP_NOTIFICATIONS_UPDATES.md)。

0.14.2排版：隔離MuMu API35的360×640dp視窗、原始視窗、深淺色與1.3倍字體比較，確認五個開關及固定底部操作可見；說明展開／捲動及基本開關亦驗證。沒有重跑遊戲或手機功能，[比較與限制](COMPACT_UI.md)。

0.14.1 可預先選擇的五開關：80項真實 controller host 檢查涵蓋意願／有效值、遷移、快速修改與 OFF 排程；產品實測另見 [FEATURE_INTENT](FEATURE_INTENT.md)，不以編譯／測試擴大資格。

0.13.3 GPS 候選：隔離剪貼簿能力、策略／交易、App 設定與實際遊戲分開記錄於 [GPS_COPY](GPS_COPY.md)。只有實際成功的表列組合取得該功能資格，不以舊四組結果或來源 carousel 測試代替。

0.12.1 直接回報：49 項診斷 policy、37 項上傳檢查與 4 組 Sites policy；原簽章建置後，既有隔離 MuMu API35 實際完成 Email 驗證、改值重設同意，以及 App → 正式 Sites → 精確收據。一般 JVM 另驗 Email 空白／填寫。沒有重跑遊戲功能、不擴大平台資格；[候選產物與證據](APP_DIRECT_UPLOAD.md)。

Sites 選填 Email：3 組 Node policy、4 組本機 Miniflare／D1 HTTP 測試與 TypeScript 檢查通過；瀏覽器完成選檔、同意、Email 提報及私人明細。公開入口另以無 cookie HTTPS 實測頁面 200、合成匿名提報 201，以及後台／偽造身分 401、缺同意／非法格式 400、跨站 403。正式已登入非站長帳號仍待驗。保留 [Sites 專項限制](../server/sites/README.md)。

診斷網站：原接收端 7 組與網站 5 組 loopback 測試通過；瀏覽器使用合成資料完成同意上傳／後台登入、明細與處理狀態保存。未部署主機或 HTTPS，不代表已可對外收件；[設定與待驗項目](../server/diagnostics/README.md)。

0.11.2 診斷／自願回報／更新檢查分項證據見[專項驗證](DIAGNOSTICS_UPDATES.md)。接收端部署與未來較新版的實際更新安裝仍待驗，不擴大 Android／遊戲資格。

本輪 0.10.3 執行狀態／關閉全部的分項證據見[專項驗證](STATUS_ALL_OFF.md)，不擴大既有遊戲／平台資格。

## 四組顯示移植：MuMu 限定本輪

使用者本輪縮減為 MuMu，無手機驗收；[最新功能／相容矩陣](DISPLAY_PORT_RESULTS.md)、[逐項實測與失敗原件索引](DISPLAY_PORT.md)。同一原簽章 0.9.5／Game157 已在 API32／35 觀察表列四組 ON／OFF；API35 遊戲重啟新 PID 自行重綁通過。API32 先前重啟遇到音訊 native crash，完全停止 Lens 的原遊戲也在同函式崩潰；0.9.5 僅回歸遊戲先開，不宣稱重啟通過。缺樣本、Root 拒絕、跨帳號及耐久仍待驗，不以 build／CI 或來源 repo 的結果代替。

## 0.7.3追加156.1：MuMu API32／35基本待種花苗

| 精確組合 | 本次結果 |
|---|---|
| API32/x64-libnb＋156.1/code1793076318 | 首次載入、名稱／縮字、OFF原名字級還原、同程序再ON通過；357不變 |
| API35/x64-libnb＋156.1/code1793076318 | 首輪ATTACHING END UNKNOWN未重送；正常重開後新程序單次載入、名稱、OFF還原、再ON通過；照片卡首輪省略、再ON後完整的差異保留 |

兩台皆由既有Root標準PM降版保留登入，不清資料、不改遊戲APK。使用同一已發布0.7.3，
產品普通App執行確認／載入／開關，沒有研究APK／額外顯示模組依賴。
API35原48份＋首輪UNKNOWN1＋正常1共50份，最終194 thread TracerPid0；
API32原7份＋正常1共8份，最終171 thread TracerPid0；各原件與新增journal SHA皆保留。
最終API35正常關閉，API32 ON／ready1／adbd2000。只驗待種花苗，不能轉記探險、完整重啟
或九組通過，亦不能以API32代替API31。[完整證據與限制](PRODUCT073_GAME1561_STOCK.md)。

## 發布後0.7.3：MuMu Android15／API35＋157待種花苗通過

依使用者要求沿用MuMu12本輪範圍，只驗待種花苗開關，探險略過。
既有新index5身分及新boot核對後，保留登入正常升級精確157及原簽章0.7.3；研究三APK
檔案保留後移除，不使用額外顯示模組。實際普通產品App Root及單次正常載入成功。

| 組合／本次範圍 | 結果 |
|---|---|
| 0.7.3／API35 x64-libnb／157.0 code1793360009 | 首次ON、庫存完整裝飾名／長名縮小、直接OFF原名字級還原、同程序再ON通過；357不變 |
| 同APK其他平台／遊戲／探險／重啟 | 本輪沒有新增資格；API32見前次UI顯示延續，完整ON-OFF為0.7.2獨立證據 |

同boot、PID2380/start16266/UID10068。原47份歷史SHA不變，正常只新增一份journal，
OFF及再ON不再載入，最終同一份SHA不變、ready/control1、168個thread TracerPid0、adbd2000。
產品journal維持RETURNED_UNVERIFIED，成功另依畫面與新鮮renderer狀態，不竄改歷史。
沒有發現本範圍產品相容故障，未修改或重發0.7.3。[完整本輪結果](PRODUCT073_API35_STOCK.md)。

## 0.7.3/code29：桌面圖示／固定直式

原簽章新APK、原版本保留；Manifest資源及portrait=1核對。只操作已授權index4同boot，
MuMu橫向桌面實際出現新放大鏡／花苗圖示，點圖示後App為1080×1920直式，
ActivityManager實際SCREEN_ORIENTATION_PORTRAIT。只讀核對後Switch true、已啟用；
157同PID14218/start280512的待種花苗完整名稱保持，沒有第二次載入。
八項封裝native／digest entries與0.7.2逐位元相同，六筆研究歷史及唯一產品journal SHA不變。
最後188個thread TracerPid0，研究三APK仍不存在；本版不新增其他平台／重啟驗收主張。
已依本次使用者明確授權上傳同控制中心發布庫；[完整紀錄](PRODUCT073_ICON_PORTRAIT.md)。

## 2026-11-11：0.7.2／API32＋157待種花苗通過

後續已定位前次su-c逾時為內建Root授權自動拒絕；普通App取得授權後，隔離CPU15例、
正常PM-JNI／timeout收容／新程序回歸均實跑通過，才整合產品。原簽章0.7.2/code28
只安裝新index4；三個研究APK事先移除，使用內建Root＋單一產品APK。

| 本版／平台／遊戲 | 待種花苗名稱／縮字 | OFF還原／再ON | 其他 |
|---|---|---|---|
| 0.7.2／MuMu API32 x64-libnb／157.0 code1793360009 | 實測通過；首輪需重開花苗頁刷新舊卡片 | 實測通過；同PID沿用renderer、無第二次載入 | 探險略過；捲動／重啟／長時間未驗 |
| 0.7.2／API31、API34或其他遊戲 | 未通過／未驗 | 未通過／未驗 | 不承接其他APK或自有JNI資格 |

精確PID14218/start280512/UID10041，357庫存不變；一筆產品journal於ON／OFF／再ON
SHA一致，仍RETURNED_UNVERIFIED，成功依畫面與fresh status分層判斷。原六筆研究歷史
及UNKNOWN保留；最終173個thread TracerPid0。最終依使用者要求留ON。
[完整版本、artifact、研究及實機證據](PRODUCT072_API32_STOCK.md)。
API32不是必要API31，九組目標仍未完成。下列尚未通過的API32描述為先前階段歷史。

## 2026-11-11：API32開放前的普通App Root／平台匯出研究

使用者授權確認後端、通過才開放。僅index4開啟內建Root並正常重啟；新boot實際API32／
x64-libnb／原Permissive。自有普通App實際su-M exit2（不支援-M），獨立API32 root-only
su-c與關閉stdin後的查詢均未在10秒內完成；無scope及帶load_pid兩負例實際拒絕。
三份收據保留，沒有native attempt，adb root回讀後恢復UID2000。平台ELF另缺現有API35
adapter使用的GetTrampoline2及IsNamespaceNativeBridged。因此資格尚未通過，產品0.7.0
及守門不改，未假稱待種花苗ON／OFF成功；探險略過。見[API32研究](API32_MUMU_BACKEND_RESEARCH.md)。

## 2026-11-11：使用者另指定MuMu內建12＋157

登入後已按使用者最新範圍**只檢查待種花苗、略過探險**：新boot／精確157及SHA
再次核對，實際進入357庫存；0.7.0仍顯示NativeBridge暫不支援、唯一Switch停用。
故ON／OFF及還原仍未驗成，不是功能通過。沒有native載入、attempt或遊戲物品操作。
目前保留登入並回到待種花苗頁；下段是前一次登入前的歷史。

只啟動既有新index4／SeedLens-Isolated-A12，實際API32／x64／libnb.so。
精確157.0原簽章完整splits安裝後SHA吻合，原遊戲已到出生日期頁；未登入，
本輪未重現官方API31的SEVL崩潰。原簽章0.7.0實際顯示NativeBridge暫不支援、
Switch停用，沒有Root／native載入或新attempt；維持原Root未開及SELinux，正常關機。
因此僅遊戲啟動分項成立，產品功能未通過，也不能算API31通過。
詳見[MuMu12獨立結果](MUMU12_GAME157_VALIDATION.md)。

## 2026-11-11：Android12／API31＋157再次實測

既有授權API31 x64隔離機重新冷開機，精確157.0/code1793360009及完整原簽章
base／split SHA核對一致。原遊戲單次正常啟動，PID4706／UID10149在
Unity+0x59972c遭遇SEVL未支援、SIGILL退出；發生於透視鏡載入前。
因此該組仍未通過，沒有安裝／載入0.7.0，也沒有兩頁功能成功證據。
16筆原研究歷史SHA不變；產品x64守門仍只API35，原生ARM64／API31仍未驗。
本輪shell su-M被拒，adb root僅供讀取證據，不計產品Root資格。
詳見[本輪精確環境與失敗證據](GAME157_PLATFORM_STARTUP.md)。

## 0.7.0/code26：使用者指定的單頁精簡版

移除三分頁、宣傳文案、外觀選單與常駐技術資訊；保留離線圖示、功能Switch／一句說明、
簡短狀態／錯誤、版本與開發者。必要同意原頁展開，OFF直接操作；只讀核對及受限時OFF
入口保留。controller／native守門、單一操作鎖、UNKNOWN與簽章原樣保留。

APK SHA256 `caba3b1f299fcda053b2dc121074ab75cf30510d9f94c3435ecbee683b9ce364`，
原9080…34a7e憑證；版本遞增，0.6.7原件保留。完整建置的Compatibility55、InstalledNative29、
GameSession27、LensStatus102、LensContext34、ZIP layout10／paired digest4通過；
native executables仍只編譯，API31／34開關仍false。

僅新index5／SeedLens-Isolated-A15／created1794181954477010，boot400309d5…5a35，
實際API35／x86_64／libnb.so。-r升級保留資料及46筆原歷史，未啟用TalkBack。
實際橫向／直向顯示單頁；只勾一項送出disabled，取消後兩項清空，兩項新確認後才送出一次。
156.1/code1793076318新程序34348/start790028/UID10068實際庫存名稱／長字縮小、
App新鮮READ已啟用、直接Switch OFF及原名／字級還原，庫存357未變。
最終同程序156.1 ready/control0、189個thread TracerPid0，adbd UID2000；原46筆SHA不變，
正常新增一筆後共47筆，journal仍RETURNED_UNVERIFIED。
暫時portrait鎖已還原原free／auto1／user0。最初final-preview圖是只讀處理中，
最終以final-settled的OFF畫面為準，不偽造畫面狀態。

此版只做本次介面改動所需基本回歸；新APK的捲動、重啟／其他遊戲及其他平台尚無完整
新證據，不能承接下方0.6.7矩陣。未領回探險樣本及API31／34原遊戲啟動障礙仍保留。

## 2026-11-11：森林手帳原生UI分項

原簽章新UI僅在授權index5／API35隔離機實測；圖片Windows封裝反斜線問題
已以flat asset及raw ZIP拒絕檢查修正，舊0.6.0–0.6.3失敗原件保留。淺深色、橫向、
320dp／大字、原頁開關確認、取消／分頁／離開清除與鍵盤已有分項證據。
0.6.7/code25另實測屏障遷移／App重啟、OFF／只讀不清除限制，新157遊戲程序重新同意後
兩頁ON／OFF、庫存長名縮小及真離屏返回。156.0／156.1各在首輪與正常遊戲重啟後
獨立重驗庫存完整長名、真離屏返回及直接OFF原名字級還原，原42筆不變，四個正常程序
各新增一筆後總46筆SHA保留。兩版目前帳號只有三筆水果、無未領回花苗，該頁待樣本。
使用者明確要求只做原定基本驗收；TalkBack是開發者額外加入，已停止／還原，不作門檻。
Android12／14／九組矩陣未因此通過，詳見[本輪UI驗收](FOREST_UI_QUALIFICATION.md)。

### 同0.6.7/code25的基本功能矩陣

| 平台／路徑 | 156.0/code1792142832 | 156.1/code1793076318 | 157.0/code1793360009 |
|---|---|---|---|
| API35／x64-libnb | 庫存首輪＋重啟的名稱／長字／離屏／OFF已驗；探險缺花苗樣本 | 庫存首輪＋重啟的名稱／長字／離屏／OFF已驗；探險缺花苗樣本 | 庫存名稱／長字／離屏／OFF、新程序再啟用及探險短名／OFF已驗；探險長名與真離屏待驗 |
| API34／x64-NativeBridge | 原遊戲在Lens載入前SEVL崩潰，產品未通過 | 原遊戲在Lens載入前SEVL崩潰，產品未通過 | 原遊戲在Lens載入前SEVL崩潰，產品未通過 |
| API31／x64-NativeBridge | 原遊戲在Lens載入前SEVL崩潰，產品未通過 | 原遊戲在Lens載入前SEVL崩潰，產品未通過 | 原遊戲在Lens載入前SEVL崩潰，產品未通過 |

ARM64獨立評估：本輪沒有可完成原遊戲／產品實測的原生ARM64目標；Linux軟體guest
未達穩定開機門檻，不承接上表x64或舊0.3.1正式節點資格。預設x64守門仍只API35/libnb。
原定未完成項目只保留兩頁名稱／縮字／捲動重用／OFF／遊戲重啟與指定版本相容性；
不為本輪再加TalkBack、額外模組或其他功能驗收。

## 2026-11-11：共用候選dispatcher實跑及UI優先順序

API34新boot57c7678f…b0e2／server526/start1526兩次完整讀值相隔68.445754秒，正常
更新同lab signer的client13／carrier11。三個scope拒絕、新boot普通App Root後，普通
UID10195自行發起PM命令，probe5966正常、6811故意UNKNOWN42精確收容、7634新程序
回歸各有獨立JNI／Java／journal證據。原30份及最終57份自有收據、26份signal SHA
逐份保留，正常關閉／SDK與私人映像不變。產品候選未安裝、Game未啟動，九組未升格。
使用者其後明確選擇先完成森林手帳UI，原平台必要門檻不變。見
[共用來源實跑](API34_PRODUCT_INTEGRATION.md)與[最新交付順序](STAGED_DELIVERY_PLAN.md)。

## 2026-11-11：API34共用來源與禁止安裝的候選

新增明確unsigned API34來源，與API31可同APK；預設／signed的x64仍拒絕API34。四種實際
Java旗標變體各55項及反向旗標拒絕、native四種編譯變體各111項policy執行通過；四個
建置模式真負例在工具／key／輸出前拒絕。預設及兩候選同開兩份完整unsigned APK的
真正App constants、root/host編譯旗標、cache／adapter marker、SHA配對及16KiB封裝
另核。兩者均未簽名／安裝／交付，原0.5.2 signed SHA不變。共用dispatcher carrier11／
client13已準備，尚不承接直接adapter批次的裝置資格；遊戲SEVL／九組仍未完成。
見[整合與待驗](API34_PRODUCT_INTEGRATION.md)。

## 2026-11-11：API34 普通 App PM／JNI 正常、timeout與新程序回歸

同獲准 AVD的新boot1452fea3…f72d／server526/start1547兩次完整讀值相隔73.671874秒，
正常安裝原研究簽章client0.0.12／carrier0.0.10並保留UID與歷史。三項scope拒絕及新boot
普通App Root先核；之後普通UID10195自行發起PM命令，自有probe5507正常、6241故意
timeout42／UNKNOWN精確收容、6922新程序回歸各有獨立證據。兩正例含真namespace／JNI／
單worker／七階段journal與90秒Java FINISH PASS／退出，非單憑loader0。原26份signal及
最終30份自有收據逐份保留，UNKNOWN SHA不變；adbd診斷均回UID2000。未啟動Game／
產品，原遊戲SEVL障礙與九組未通過不變。見[本次完整研究鏈](API34_PM_FLOW_RESEARCH.md)。

## 2026-11-11：API34 獨立 PM／JNI 研究準備

固定 Android14 AOSP header核對後新增四參數 adapter與自有 PM runner，精確 SDK／
bridge准入在 ART查詢之前，namespace候選與實際 bridged load確認分開；產品dispatcher
及預設研究准入不改。原研究簽章新 carrier0.0.10／client0.0.12、runner／host SHA、
stored ELF／16KiB封裝與 scope／ABI host檢查通過；API31／35研究 host及 PM runner
另編譯回歸通過。本 checkpoint尚未安裝／執行新研究件，沒有 API34 PM／JNI或遊戲
通過。見[新來源與待驗門檻](API34_PM_FLOW_RESEARCH.md)。

## 2026-11-11：API34 私人 Root 的普通 App 分項通過

既有獲准 API34 x64 AVD 以私人 Magisk31.1 ramdisk 冷啟動，官方管理器標準 setup
自行重啟後，新 boot d2306435…2f11／同 server525/start1162 的完整服務讀值相隔
114.817735秒。Enforcing、原 bridge、Zygisk0與空 modules均實讀；兩項 scope拒絕
仍在 Root query前停止。首次未授權 su exit13失敗保留；管理器僅授權自有 UID10195，
新普通 App PID5403的 PATH su-M 實際 exit0、UID0/magisk domain、self/PID1 mount
namespace及同 boot核對通過。原26份 signal及三份 Root收據 SHA逐份保留。
沒有 PM/native載入、Game或產品操作，API34 PM backend及產品守門仍拒絕，遊戲既有
SEVL失敗／九組未完成不變。詳見[本次 Root 實測及界線](API34_MAGISK_RESEARCH.md)。

## 2026-11-11：API34 stock Root對照與private ramdisk

API34另次stock boot2846db04…1c45、同server516/start1500兩次服務讀值相隔87.123秒，
普通App0.0.10／UID10195的缺scope與附load_pid負例在Root query前拒絕，明確僅讀scope
的PATH su-M實際IOException，App Root未證實。原26份signal收據／原157 SHA與產品/
attempt不存在狀態保留。官方流程單次patch私有副本，新image SHA4c45244a…1025；
host另核CPIO／官方payload／原init壓縮備份及verity／encryption，除init其餘stock
entry不變。原失敗與parser拒絕保留。正常關閉後host／埠消失、SDK四SHA不變；私人
image尚未啟動，不把patch／安裝研究APK當Root／loader／產品通過。
見[完整範圍](API34_MAGISK_RESEARCH.md)。

## 2026-11-11：API34私人Root的host前置準備

既有獲准API34 AVD在guest關閉前後核對下完成11個自有設定／磁碟檔冷備份、來源／備份
SHA逐份吻合；官方Magisk31.1 APK／patch script與五個x64 binary已核，原SDK未改。
研究client0.0.10新增明確API34僅讀Root scope，禁止load_pid；原PM backend仍拒絕API34，
94／77／38 host檢查及原lab簽章／封裝通過。尚未push、patch、安裝Root或0.0.10；
不算普通App Root、loader或產品通過。見[準備及界線](API34_MAGISK_RESEARCH.md)。

## 2026-11-11：API31同0.0.4的自有回復與失敗控制

既有API31 x64新boot845ff2a1…bf12／libndk_translation／Enforcing／UID2000，同server516/
start2038的兩次當前服務讀值相隔79.761秒後正常升級相同0.0.4。普通App UID10152/
自身ELF62，六例各單次：無效模式拒絕、baseline返回、原UDF另核exit86、負marker
無intent且另核exit89；正例native1/2/3/4／canary與Java返回，完整siginfo仍未證實。
alarm另外核signal14，不單憑1/2收據宣稱timeout。原16份自有收據及16份Root研究attempt、
產品0.4.1／原157完整SHA保留，無產品attempt，Game／Lens未啟動。正常關閉後host／
埠消失、SDK四SHA及私人Root ramdisk SHA不變，index5仍關閉。三平台受限UDF回復分項
現已獨立執行，未驗任意Game／事件／多執行緒回復、Root注入或原生ARM64，九組及UI
三階段仍未完成。見[案例與比較](ARM_SIGNAL_CONTEXT_RESEARCH.md)。

## 2026-11-11：API34的0.0.4受限自有回復另驗

既有API34 x64另次boot66966298…5693／libndk_translation／Enforcing／UID2000，同
server540/start1757的當前服務／display讀值相隔80.471秒才升級相同0.0.4。普通App
UID10194實讀ELF62；無效模式拒絕、baseline返回、原UDF仍exit86；負marker在無write
intent下另核exit89。正例有native1/2/3/4／canary守門及Java RETURNED，但code=-6與
address差12 bytes，完整context仍未證實；alarm另核signal14。原16份自有收據、原157
完整SHA及產品／attempt不存在狀態保留，Game未啟動。正常關閉後host／埠消失、SDK四
SHA不變、index5仍關閉。這是API34自己的受限回復證據，不改API31或任何產品資格。
見[案例及界線](ARM_SIGNAL_CONTEXT_RESEARCH.md)。

## 2026-11-11：API35的0.0.4受限自有回復實測

新index5另次正常啟動，新boot1d2d9312…0437／API35／libnb／原Permissive，同server808/
start625及兩次當前服務讀值相隔70.791秒。0.0.4在普通App UID10062實讀ELF62；六個新
程序各單次：無效模式拒絕、baseline返回、原UDF仍fault後exit86；負marker的其餘守門
吻合但無write intent，另核exit89。正例取得native1/2/3/4、canary守門與Java RETURNED；
code0／signal address仍不符硬體context，完整context未證實。alarm另核signal14，不能
從1/2收據猜通過。16份自有舊收據、38份attempt、產品／遊戲原件SHA逐次不變，未啟動
Game／Lens。正常關閉後CLI實讀雙false，SDK guest／埠不在。這是自有UDF回復能力，
API34／31與產品九組沒有升格。見[案例及界線](ARM_SIGNAL_CONTEXT_RESEARCH.md)。

## 2026-11-11：API35同0.0.3的獨立控制完成

原新index5正常單次啟動，新boot803b1862…547c／API35／libnb／原Permissive／UID2000，
同server807/start585及兩次當前服務／display讀值相隔85.922秒。相同lab 0.0.3在普通App
UID10062實讀ELF62；無效模式在native前拒絕，baseline與WFE單獨返回；刻意alarm的自身
PID3138另由Zygote確認signal14，parser僅1/2仍不自稱timeout通過。十份舊研究收據、
38份attempt、產品0.5.2與精確157完整SHA逐次保留，Game／Lens未啟動、控制OFF；無
新增Root provider／模組／產品依賴。正常shutdown後CLI實讀雙false，SDK guest／埠
亦不在。三平台WFE／alarm對照現已各自執行，九組產品與UI三階段仍未完成。
見[結果與比較](ARM_SIGNAL_CONTEXT_RESEARCH.md)。

## 2026-11-11：API34獨立WFE與實際alarm退出控制

API31正常關閉後，在既有API34 x64新boot62dc3e1a…d3fb、同server546/start2030的兩次
當前服務／display讀值相隔81.447秒另核，才正常升級同0.0.3原lab簽章APK。普通App
UID10194／自身ELF62，原十份0.0.2自有收據SHA、原157完整SHA及產品／attempt目錄
不存在狀態保留。無效模式在native前拒絕，baseline返回；獨立WFE進handler後exit86，
完整context未證實；刻意alarm案例3.406秒、native只有1/2，另由Zygote確認PID5001
因signal14終止，不能單憑armed-unconfirmed parser結果宣稱通過。正常關閉後host／
埠消失、SDK四SHA不變、index5仍關閉。產品與九組未升格，API35的0.0.3另驗。
見[獨立結果與界線](ARM_SIGNAL_CONTEXT_RESEARCH.md)。

## 2026-11-11：API31獨立WFE與逾時控制實跑

新研究0.0.3/code3在既有API31另次boot／同server兩次服務讀值後正常升級，保留原十份
0.0.2自有收據、16份研究attempt、產品0.4.1及精確157原件SHA。無效模式在native前拒絕，
baseline返回；WFE單獨進handler並由Zygote另核exit86，完整context仍未證實。刻意等待的
alarm案例實際instrumentation3.391秒、native僅1/2，parser仍armed-unconfirmed；另由
Zygote確認自身PID5130確因signal14終止，才記這次自有逾時退出控制通過。無PC／context
修改、Game／Lens未啟動。正常關閉後host／埠消失、原SDK與私人ramdisk SHA不變；
API34／35未執行新案例，產品資格與三階段仍未完成。見[研究分項](ARM_SIGNAL_CONTEXT_RESEARCH.md)。

## 2026-11-11：API31的同APK訊號對照與正常關閉

API34關閉後才啟動既有API31 x64／5580，Google APIs套件revision14（其source.properties
與官方r14 ZIP內皆寫12，已另核中繼檔）、私人Magisk ramdisk原SHA
不變，API31／libndk_translation／Enforcing／新boot96f23546…c924。相隔75.547秒的當前
Power／Window／display ON與同server533/start2326另核，普通研究App UID10152實讀ELF62。
同0.0.2 APK的三個參數負例在native前拒絕，baseline返回；raise／UDF／SEVL／pair各自
記錄後exit86，另由Zygote確認。UDF／SEVL／pair的PC／marker／SP分項吻合，但signal
code／address不符，完整context仍未證實；pair停在SEVL，未驗WFE。三秒alarm未觸發。
未啟動Game／Lens，原產品0.4.1、精確157原件、16份研究歷史SHA及產品attempt不存在狀態
逐次不變。正常關閉後等待SDK helper退出，再核host／埠消失、SDK四SHA與私人ramdisk
不變，index5仍關閉。見[完整對照及研究界線](ARM_SIGNAL_CONTEXT_RESEARCH.md)。
這是平台研究分項；API31／34產品與九組矩陣仍未完成。

## 2026-11-11：既有API34 x64的自有訊號對照

新index5正常關閉並實核雙false後，才單次啟動既有SeedLens_API34_x64／5582。原SDK／
data保留，未新增環境或Root provider；實際API34／x64-libndk_translation／Enforcing，
新boot83081800…0ad4。相隔99.678秒的當前Power／Window／display ON／PM／AM讀值與
同server546/start2019另核，不以boot flag或讀取器拒絕推論產品結果。

同lab簽章0.0.2／SHA89755ce2…51bc9在普通App UID10194實讀自身ELF62。三個參數負例
在native前拒絕；baseline共同setup後返回；raise取得合成signal記錄。UDF、SEVL與pair
皆進入自有handler後退出，Zygote各自獨立確認exit86；已知PC／marker／SP對齊吻合，
但si_code=-6及address差12 bytes，完整context仍未證實。pair停於SEVL，WFE本身未驗。
未改PC／指令／translator或產品守門，未在遊戲安裝handler；原遊戲157未啟動且SHA不變，
產品與原attempt目錄皆未出現。各次回讀後adbd UID2000／Enforcing，最後正常關閉、host
與埠消失、原SDK四SHA不變。見[各案例與界線](ARM_SIGNAL_CONTEXT_RESEARCH.md)，API34
仍無產品相容資格，API31另驗。

## 2026-11-11：獨立ARM訊號probe的API35普通App對照

157有界觀察及OFF結束後，才在同新index5正常安裝原lab簽章0.0.2/code2；PM SHA已核。
三個參數負例在native前拒絕，普通App UID10062實讀自身ELF machine62。baseline共同
sigaltstack／sigaction／alarm設定後返回，SEVL與SEVL/WFE亦正常返回。raise及UDF在
自有handler記錄後終止，另以Zygote確認各自exit86，未把ADB0／instrumentation0算通過。
UDF的own PC／兩個GPR marker／SP對齊吻合，但signal code與address不符，完整context
仍未證實，parser未放寬。所有案例保留，未改PC／context／指令或遊戲；原38份歷史、
產品／遊戲SHA及OFF不變，各次診斷回讀後adbd UID2000。API31／34本probe仍未執行，
見[獨立對照](ARM_SIGNAL_CONTEXT_RESEARCH.md)，不是新增產品資格。

## 2026-11-11：0.5.2／157有界30分鐘觀察

同新index5／boot771／2075/start4318正常App新同意，僅啟用既有核驗renderer，未新載入。
UTC17:00:36.804–17:30:37.116實際1800.312秒、61份30秒只讀快照，最大間隔30.188秒；
相同boot/API/bridge/SELinux、adbd UID2000、PID/start/UID及control ON。前／中／後段
實際UI確認庫存長紀念名完整、中段整張卡離屏返回、三筆探險細分名；普通App中段／
結束各重新讀到新鮮ready／ON。正常OFF後兩頁原名／字型與原紀念截斷還原並回主畫面。

原38份SHA逐份不變、無新attempt；最後182份thread TracerPid讀值0／adbd UID2000。
61份observer的TracerPid只涵蓋leader，未當全thread連續監控；RSS快照只記本輪範圍，
不當無leak證明。觀察期間沒有研究APK／Root模組／產品bytes變更。這是有界30分證據，
不是全天或其他組合通過；探險長名／重用、API31／34仍未完成，見
[本版分項](PRODUCT052_FONT_QUALIFICATION.md)與[平台路徑查核](PLATFORM_RESEARCH_ROUTE_20261111.md)。

## 2026-11-11：獨立ARM訊號觀察工具準備，尚未部署

為研究API31／34原轉譯器是否交付可核對的自有App SIGILL context，新增獨立
`dev.ody.seedlensarmsignalprobe`；原不攔截訊號的hint baseline及其失敗不改。
工具只記錄公開NDK ucontext欄位、自己指令PC與暫存器marker，收到訊號即終止自身，
不改context／指令／translator、不操作遊戲、不開放產品守門。

0.0.1簽署原件及來源保留且未安裝；加入自身程序ELF判讀後另用0.0.2/code2及原lab簽章。
94 ELF JVM檢查、10個host parser方法、ARM64 native／Java／dex、版本／原憑證、stored
ARM64 SO與16KiB對齊通過。0.0.2 APK SHA89755ce2…51bc9，native SHA92612386…ad6fc，
原hint0.0.3及產品0.5.2 APK SHA不變。這些只有host／封裝證據，尚未安裝或執行普通App。
SIGILL收據／正常return／context吻合分開，不把預期自身exit86算遊戲成功；見
[工具契約與來源](../research/arm-signal-probe/README.md)。API31／34產品資格仍未通過。

## 2026-11-11：0.5.2／157獨立新OS boot後分項

僅在新index5正常升級原簽章完整157.0/code1793360009，資料／登入保留；來源manifest、
兩份憑證／APK SHA及IL2CPP／metadata／Unity SHA另核。產品仍同0.5.2原件，原36份歷史
逐份不變。boot4ed／8472/start176032先從正常App新同意單次載入，實測兩頁名稱、三種
庫存紀念長名完整縮字／整張卡離屏返回及OFF還原；語言設定的遊戲reload未換PID/start，
不算程序重啟。原語言讀取器錯誤要求新PID及後續重綁拒絕均在Root／載入前停止，未重啟或重送。

正常OFF／37份SHA／adbd UID2000後關閉，CLI實際Android及程序皆false才單次啟動。
新boot7719af7b…7806、API35／x64-libnb／自身ELF machine62／原Permissive及顯示參數
另核；相同產品／完整157 PM SHA、原37份歷史保留、control OFF、modules目錄不存在。
正常launcher至2075/start4318／UID10067，登入與繁體保留；未確認／舊status最終拒絕，
真正主畫面新兩項同意後才正常App單次載入。兩頁名稱、庫存三種長名完整縮字／整張卡
離屏返回及普通App新鮮ready／ON另驗；正常OFF後兩頁原名／字型及原金苗截斷還原。

兩輪first-loaded仍讀到OFF／舊程序status，原時序保留，不記成功或重送；後續真正畫面
與新鮮同PID/start ready分開驗收。新增兩份七階段journal均原樣RETURNED_UNVERIFIED，
各自載入／ON／OFF SHA不變；歷史UNKNOWN保留，總38份。最終174份thread TracerPid
讀值0、adbd UID2000、ready／enable0／control OFF並回主畫面。未新增Root、模組或研究
APK。探險只有三筆短名，長名縮字／本次OS後探險離屏、長時間及API31／34仍未通過；
見[畫面分項與journal SHA](PRODUCT052_FONT_QUALIFICATION.md)。

## 2026-11-11：0.5.2／156.1獨立新OS boot後分項

API34 scalar研究正常關閉後僅恢復新index5，原簽章完整156.1正常升級且資料／登入保留。
產品0.5.2原件不變、原34份attempt逐份不變。先在boot5ef／2463/start55603從普通App
su-M單次載入，兩頁名稱、庫存三種紀念長名／真正離屏返回及OFF原名／字型另驗；
正常OFF／35份SHA及adbd UID2000後關閉，CLI實讀Android／程序皆停止才單次啟動。

新boot4ed5c704…61d2另核API35／x64-libnb／原Permissive／ELF machine62／原顯示參數，
同產品／完整156.1 PM SHA不變、OFF／原35歷史保留、modules目錄不存在。正常launcher
至2112/start12127／UID10067，登入仍保留；未確認／舊status實際最終拒絕，真主畫面
新兩項同意後才單次正常App載入。waiting-cards中途值不當成功，另以ready／enable1
與兩頁效果、三種庫存長名完整縮字／整張卡離屏返回驗收。正常OFF後兩頁原名／字型
及金苗原截斷均還原。最終ready／enable0／control OFF、181份TracerPid讀值0、adbd UID2000。

原34份與重啟前新增第35份SHA皆不變，總36份；兩個程序各新增一份七階段journal，
結尾均原樣RETURNED_UNVERIFIED，不改寫
native成功。舊uname盤點拒絕與split空versionName讀取錯誤原件保留，皆在Root／安裝前
停止；另以自身ELF及原簽章完整來源核對後才執行唯一一次正常升級。未新增Root／模組／
研究APK或呼叫instrumentation。28／29面板收合後觸控自動展開，不是探險重用；探險仍
只有三筆短名。本版156.1 OS後分項已驗，長探險名、OS後探險離屏、長時間及API31／34
仍未通過，見[分層紀錄與SHA](PRODUCT052_FONT_QUALIFICATION.md)。

## 2026-11-10：ARM研究Root client0.0.9僅備妥

研究client原0.0.8的自身ELF classifier另以新0.0.9/code9包裝ARM-only，原lab簽章633286…8870、
原ARM verifier SHA1cb26…d460不變。94 ELF／77 platform JVM、Java／dex、version/code、
原研究憑證、stored ARM64 PIE／ABI／SHA assets及16KB對齊通過；錯ABI實際在輸出保留／
簽章前拒絕。舊0.0.7／0.0.8 APK SHA不變，新SHA7cb80bae…781a。未安裝或執行App／
su-M／PM／JNI，不承接x64版Root8資格；當前API34 guest仍須完整穩定boot及可互動Home。
產品仍0.5.2原件，研究App不加入使用者安裝條件，見[研究邊界](../research/root-probe/README.md)。

## 2026-11-10：API34 AOSP scalar-host獨立CPU對照

新scalar marker僅限既有AOSP／5590／2CPU／單thread TCG，與vector namespace分開；
只准原AOSP mapper preload並核SHA，拒絕vector marker／wrapper及錯誤parser scope。
Windows／Linux各21個host Python methods通過；八個真GDB負例明確拒絕且inferior PID0。
初次私人讀取器錯把附加PID輸出命令後的GDB0當失敗，原紀錄保留，修正後仍記實際0，
不偽稱exit1。guard結果與debugger exit分開判定。

原V3c fixture在API34 kernel實讀2CPU，UTC14:54:03.797–14:54:12.557七項全過、0 fail／skip，
故意NULL SIGSEGV／child reap另過；真inferior0／power-off、無逾時收容。host AVX flags實讀
1/1後改0/0，無vector-save wrappers。這仍只是自有CPU initramfs，不是Android／App資格。

首個Android launcher因socket路徑過長在kernel前停止，inferior／GDB0不記成功；縮短私人
路徑後，UTC15:01:02.236另輪1800秒完整Android觀察已啟動。原2CPU／4GB、worker1
ramdisk／無動畫、Watchdog／SELinux／產品15s與2s不變。完整boot／互動Home及後續
Root／JNI／三遊戲另驗；未將其他輪或API31證據轉記。本輪未改產品bytes，見
[AOSP紀錄](API34_AOSP_ARM_LINUX_RESEARCH.md)及[scalar範圍](../research/tcg-scalar-host.md)。
本輪首次普通shell metadata於UTC15:03:27 exit0：UID2000／Enforcing／API34／ARM64-only、
新boot37eb10f7…b4e9、NativeBridge0／原AOSP fingerprint、no-animation1／CPU0-1；
當時boot flag與system_server皆空，僅身分已驗，不是完整開機。
後續兩個server485／1366於UTC15:09:10／15:16:35遭原Watchdog終止，註記分別在APEX
class loading與Power Notifier→Telephony／ServiceManager；不是同一固定卡點的根因證明。
新server雖flag1，current Power boot仍false，無完整proof／Home。普通shell讀到兩份原OAT
header（services speed-profile、adservices speed），未執行Root／重編譯，不以檔案存在推論
實際每個method走AOT或效能原因。UID2000／Enforcing／同boot／sync後正常提前關閉，
UTC15:18:17真inferior／GDB0、無逾時收容。timer無額外動作，observer因host已退出拒絕；
未執行native套件／Root provider／研究APK／產品，九組與三階段均未完成。
本輪關閉後24檔冷備份大小／SHA及四SDK原映像SHA吻合，專用distro無QEMU／sync後才
回收cache記憶體。下一個同AVD一核scalar對照用獨立marker／既有59b mapper，拒絕跨
scalar cores／preload及vector scope；Windows／Linux22 methods、真GDB十二個PID0拒絕
通過。UTC15:22:51–59原V3c實讀1CPU，7/7及NULL／reap通過、真inferior0無收容。
SDK CPU輪ADB警告保留，Linux server另啟；UTC15:23:54另輪1800秒完整Android觀察
才開始，仍須獨立核當前API／boot／Enforcing／完整服務及可互動Home，未授予產品資格。
一核scalar輪其後也未通過：bootfda655d1…637b／實讀CPU0，server473/start19044多次
flag1但current Power未完成；UTC15:38:05原Watchdog於main biometric cleanup註記終止，
另有Bluetooth SIGABRT。診斷metadata成功、screencap90秒讀取逾時，沒有PNG／Home／
互動驗收，也未因逾時重啟／載入。新server1531/start97979仍Power boot未完成。
UID2000／Enforcing／同boot／sync與console AVD另核後正常提前關閉，UTC15:41:08真
inferior／GDB0、無逾時收容，timer不再動作；native／Root9／JNI／遊戲／產品皆未執行。

## 2026-11-10：0.5.2／156.0獨立新OS boot後回歸

唯一新index5正常OFF／原33份SHA保留／adbd UID2000後正常關閉；CLI實核Android及
模擬器程序皆停止，才啟動同機。新boot553dee59…8921、API35／x64-libnb／原Permissive
另核，同0.5.2與精確156.0完整PM SHA不變；control仍OFF、舊status不自動授權，modules
目錄不存在。本輪未啟動研究Root client，沒有新套件、Root／安全設定或產品bytes變更。

正常launcher至2103/start9454／UID10067，登入保留；真主畫面、未確認啟用與舊status
最終拒絕、新兩項同意另有實際畫面。從普通產品App su-M單次載入，waiting-cards中途
結果保留，稍後同程序ready／ON與真正兩頁驗收分開。庫存紀念長名完整縮字、整張卡
離屏返回同名；探險三筆細分名完整。正常OFF後兩頁原名／字型及原紀念截斷均還原。

最終control OFF／enable0／ready，183份thread TracerPid讀值0、adbd UID2000。原33份
attempt SHA逐份不變、新第34份七階段至RETURNED_UNVERIFIED，不改寫成native成功。
03為半高庫存、04實際亦非探險；21面板收合與22捲軸未移動都不記離屏重用，原件保留。
本版156.0的OS後分項已驗；探險長字／真正離屏、長時間及API31／34仍未通過，見
[完整本版邊界](PRODUCT052_FONT_QUALIFICATION.md)。

## 2026-11-10：156.0新樣本兩頁與真正遊戲重啟

本人完成新樣本帳號後，仍是9084/start359211，不能把換帳號當程序重啟。control OFF、
32份attempt與精確產品／遊戲PM SHA重核，再從真主畫面新同意啟用既有ready，不重送
native載入。三筆探險實顯葉子帽／三葉細分名，庫存三種紀念長名完整縮字、整張卡離屏
返回同名；OFF後兩頁原文／字型及庫存原截斷還原，庫存25/80。

探險只有兩排／三筆，尚無整張卡真正離屏或長字縮小證據。暫改同機wm高度後遊戲等比
縮放，未形成有效證據，已實讀還原原無override的1080×1920／density280；滾輪及觸控
觀察不足亦不記成功，面板收合不冒充重用。沒有額外套件、Root模組或產品bytes變更。

正常OFF／force-stop／launcher至15495/start499521／同UID10067，真主畫面另核；未確認／
舊status最終拒絕及新同意後，才正常App單次載入。waiting-cards不算成功，另以ready／
真正兩頁名稱、庫存長名／離屏返回與兩頁OFF驗收。原32份SHA不變、第33份七階段journal
至RETURNED_UNVERIFIED，歷史UNKNOWN保留；最終control OFF／enable0，182份thread
TracerPid讀值0、adbd UID2000。探險長字／離屏、OS／長時間與API31／34仍待驗，見
[本版樣本與限制](PRODUCT052_FONT_QUALIFICATION.md)。

## 2026-11-10：0.5.2／API35／156.0庫存與新程序分項

本人完成登入後，本次帳號庫存357/30、探險只有三筆完成水果，沒有花苗探險；本人將稍後
換樣本。本輪不領取／派遣。精確156.0與同0.5.2 APK在PID3056/start65165及正常遊戲重開
9084/start359211，各自從正常App新同意單次載入；未確認／舊status最終拒絕，waiting-cards
不記成功，另核同程序ready與實際畫面。庫存五週年玩具珠寶長名完整縮字、整張卡離屏
返回同名及OFF原文／大字／原截斷，兩個程序皆已驗。首輪啟用時是登入後探險地圖收合
面板，保留此上下文；重開輪另有真正主畫面截圖。

原30份attempt SHA逐份不變，新兩份持久journal含RETURNED_UNVERIFIED，不倒填native
成功；renderer／畫面獨立驗收。總32份、最終control OFF／enable0，175份thread TracerPid
讀值0、adbd UID2000；產品及完整splits PM SHA再核。花苗探險分項、OS／長時間及API31／34
仍未通過，詳見[本版分項與樣本限制](PRODUCT052_FONT_QUALIFICATION.md)。

## 2026-11-10：研究Root client0.0.8程序ELF及普通App Root實核

新MuMu觀察到uname與實際ELF／PM ABI不同後，只修改研究工具：固定讀取自身
`/proc/self/exe`的64-byte ELF header，與封裝runner ABI／primary ABI及精確API共同核對。
Root與PM命令各自核對，收據保留process machine／uname／packaged ABI；沒有把uname
當原生ARM證據。API34 x64、API32、ARM35、錯ELF／錯ABI／未知版本仍拒絕，產品守門未改。

94 ELF與77平台JVM測試、Android Java／dex、原lab簽章、單x64 stored runner／ABI／SHA與
16KiB對齊均通過。新研究包0.0.8/code8，SHA c5d6bc10…a38845；native runner沿用b22877ed…
6ce84，舊0.0.5／0.0.7 APK SHA不變。本人完成登入後才正常同簽章更新0.0.8；普通App
UID10052實讀自身ELF62／uname aarch64／封裝x64，su-M exit0、uid0／ksu domain、同boot
及global mount view另核。只讀Root、不傳native載入參數，原30份attempt／舊Root收據
SHA不變、control OFF、遊戲PID/start/UID不變，adbd回UID2000。原host CRLF比較失敗
保留，後續僅唯讀重核，沒有重跑instrumentation或改raw收據；不繼承0.0.5的PM／JNI。
詳見[研究包範圍](../research/root-probe/README.md)與[實核](API35_APP_ROOT_FLOW.md)。

使用者已決定先不使用雲端；[先前備案](ARM_CLOUD_RESEARCH_OPTION.md)保留為歷史，
不進行帳號、訂閱或雲端裝置操作。API31／34本機資格仍未通過。

## 2026-11-10：既有 AOSP AVD 的1vCPU對照，僅CPU gate通過

2vCPU輪仍無當前Power／Window完整開機與桌面資格，已核UID2000／Enforcing後正常關閉、
實際inferior/gdb0。原新AVD冷態僅將guest CPU由2降為1；新獨立marker／helper／明確前後端
CPU數守門通過C35、Python11及真GDB拒絕，原四種helper重建SHA相同。自有V3c實際7/7、
NULL／reap控制與真exit0，kernel確認1CPU。完整Android另輪驗證，不轉記Root／JNI／遊戲
成功，見[對照來源與界線](../research/tcg-one-core.md)。產品0.5.2／守門未變。

同單核心輪保留四次stock Watchdog與早期network失敗；兩個原廠網路套件各自一次背景ART
編譯與獨立speed回讀完成後，後續server4779在UTC12:13:30／12:15:32通過同boot／同PID/start
的當前Power／Window／PM／AM完整核對，並實際擷取Launcher畫面。桌面互動及後續普通App
Root／JNI／遊戲仍分開驗證，不能把開機證據升格成產品相容。另有雙核心多執行緒研究的
[獨立守門與host測試](../research/tcg-aosp-multi-thread.md)，尚未執行該CPU／Android配置；
保留目前單核心guest繼續互動核對，不因準備另一配置而中斷正在進展的開機輪。

後續互動前的身分核對發現4779已消失，因此在任何Settings啟動／input前停止。獨立錯誤log
實記UTC12:16:35同server的Lost network stack fatal，不能把先前兩次開機讀值算成穩定桌面。
12:19:05新鮮核對server6279／UID1000與原4779不存在後，舊proof原bytes保留為歷史、撤回
部署gate；沒有建立桌面互動通過紀錄、未跑native／Magisk／App。正常關閉後真inferior/gdb0、
無逾時或收容；四次Watchdog與兩次network fatal分開保留，不將後者誤記第五次Watchdog。

在無存活QEMU／目標埠可用及原SDK四SHA核對後，同AVD冷態只恢復原核准的2vCPU，
新的多執行緒配置實際V3c7/7、故意NULL／回收控制、kernel2CPU及真inferior/gdb0均通過。
完整Android另於UTC12:21:27以固定1800秒啟動，仍待新的boot／桌面互動及普通App後續驗收；
不是兩核效能勝出或API34產品通過。產品APK／守門不變，原四台及台中未操作。

該多執行緒輪實際32個APEX／各self-test0；最初metadata讀取120秒逾時後，同QEMU仍存活且
kernel持續進展，僅做有界唯讀重查。UTC12:31:28完整回讀新boot／UID2000／Enforcing／
API34／ARM64-only／NativeBridge0／CPU0-1，boot flag仍空。首server511於12:37:16被stock
Watchdog終止。原廠shell su0唯讀堆疊與外層UID2000另核，字型、ICU與權限各快照不等於
永久deadlock原因；首讀取腳本括號錯誤exit2亦保留，不誤記成平台失敗。沒有普通App Root、
native loader／JNI或遊戲資格；[原生ARM雲端備案](ARM_CLOUD_RESEARCH_OPTION.md)僅查文件，
沒有建立或啟動付費裝置。

第二server928於UTC12:46:55再被stock Watchdog終止；強proof於原界限無完整開機，capture
因無proof拒絕。VM仍實際存活，未把查詢結束誤當VM退出。按原定正常關閉，最終UID2000／
Enforcing／API34／ARM64／同boot且flag空白；12:49:40真inferior/gdb0、無逾時／收容，
無QEMU殘留。未啟動新的ARM guest，API34產品仍未通過。

## 2026-11-10：恢復既有新index5，僅新boot平台／Root核對

AOSP正常退出後，才恢復唯一已核准的新API35 index5，未操作原四台／台中。新boot與
精確0.5.2/code17、156.0/code1792142832完整PM APK SHA均核。MuMu的uname報aarch64，
但app_process64與linker64實際ELF64/EM_X86_64、產品PM primaryCpuAbi=x86_64；保留
原讀取器錯誤假定uname後的拒絕，不將此機誤記成原生ARM64。

ADB Shell無PATH su（exit127），但已安裝同bytes Root client0.0.5從正常App實際su-M
返回成功。之後獨立只讀回收據，確認App UID／Root exit0／ksu domain／同boot及global
mount view；該readback結束adbd回UID2000。control實際OFF、原30份attempt SHA不變，
沒有新增產品載入。這不是本版OS後遊戲兩頁回歸，156.0登入／產品效果仍待本人完成。

## 2026-11-10：API34 AOSP 新目標 CPU gate，尚無 Android／遊戲資格

前輪 Google-APIs 單執行緒完整 Android 實際出現三次 stock Watchdog kill，boot flag 未完成；
UTC09:21 正常關閉、實際 inferior/gdb exit0，保留資料及失敗。使用者另核准 AOSP ARM64
rev4／新 AVD／5590，官方大小／SHA1／SHA256、全新6GiB data 及獨立守門已核。
新目標 V3c 自有 CPU 實際7/7、故意NULL／child-reap控制通過、正常power-off與真實exit0；
只代表CPU層，不承接成API34完整boot、普通App Root／JNI或三遊戲成功。見
[AOSP分層證據](API34_AOSP_ARM_LINUX_RESEARCH.md)。產品0.5.2/code17與守門未變。

該AOSP完整Android其後實讀API34／ARM64／Enforcing，原ramdisk32個APEX及self-test通過，
但第一輪六個自動system_server被stock Watchdog終止，未完整開機。實際PermissionController
ART狀態只有verify後，另送出一次Android原生背景speed編譯快取研究；真compiler曾實讀存活，
命令後續exit224／Broken pipe，結果保留且未重送。另次同boot普通shell實際回讀speed／
cmdline快取；快取存在不改寫失敗RPC，也不是完整boot、Root、JNI、遊戲或相容資格。

後續單獨關閉動畫輪在更早APEX裝置映射失敗、ADB offline，已正常關閉。新AOSP專用worker1
私有ramdisk另經scope／覆寫負例、原Google候選byte-identical及獨立官方工具解包核對；
實跑32 APEX／self-test0、API34／ARM64／Enforcing與兩個設定值1均實讀。但曾出現boot flag1
時PM／AM及server核對失敗，未記完整boot或桌面通過；後續只讀穩定核對繼續，產品守門不變。

## 2026-11-10：API34 ARM/Linux 新授權目標與 CPU 對照

使用者核准指定 WSL2／SeedLens_API34_ARM64_Linux／5588，新 index5 OFF／30份歷史可見／無 active loader、adbd恢復UID2000後正常關閉，原四台不動。官方API34 ARM64 rev14 archive大小／SHA1及23個解壓檔案SHA256已核，原映像不改，另建全新6GiB data。
新API34 mapper與固定vector target policy已加入來源；13項HOST guard、5個policy測試方法、6項真gdb starti前拒絕及16項既有profile evidence通過。原API31 mapper重建SHA與舊原件一致。
API34原kernel的自有V2基準實際5 pass／2 SIGSEGV fail；同V2配API34 mapper／vector-save的normal TB實際7/7，各自正常power-off／host exit0。這是CPU層，完整Android API／開機、普通App Root／JNI及三遊戲產品仍未通過，見[本輪研究](API34_ARM_LINUX_RESEARCH.md)。

後續同配置V3c亦7/7及故意NULL-fatal／reap控制通過。第一輪完整Android則因找不到Conscrypt APEX內self-test路徑，自行要求`boringssl-self-check-failed`重啟；ADB一直offline，未請求Root／安裝APK。console正常關閉、inferior exit0不算Android成功。原件／18檔冷備份保留，下一輪加錯誤logcat定位，不跳過self-test或放寬守門。

其後串列明確定位APEX的device-mapper等待失敗。私人ramdisk只增加官方APEX activation worker數1的設定，原SDK／kernel及安全界限保留；34個APEX掛載、Conscrypt self-test exit0，實際讀到Android14／API34／ARM64-only／NativeBridge0／Enforcing。暫用原廠adbd Root讀回該設定1後，已實際恢復UID2000。約24分42秒時雖出現system_server618，boot flag仍空，正常關閉；目前另輪獨立一小時安靜觀察，未安裝Magisk／APK。以上仍不是完整開機、普通App Root／JNI或三遊戲資格，詳見[同輪分層結果](API34_ARM_LINUX_RESEARCH.md)。

該一小時上限輪其後實際掃完258個system packages，最後取得的PM進展是Trichrome解壓；約58分58秒時最後實讀UID2000／API34／ARM64／Enforcing及同boot，system_server495仍在但boot flag空白。正常console關閉、inferior／debugger exit0，非逾時／無收容訊號；未請求Root或安裝研究／產品APK。24檔冷備份及原SDK四個映像SHA另核。已準備原研究簽章Root client0.0.7／44項HOST檢查，但未部署，不將研究建置轉成普通App或產品資格。

保留資料的另一冷開機輪含stock adbd Root診斷與啟動負載下自有fork測試：supervisor產品界限10/10實跑通過；ARM正常function與三種故障各達預期，真ELF仍UNKNOWN／target contained／whole exit1。新child診斷縮到injector init前的本機設定，尚未修好；唯讀SELinux候選僅17項getter／拒絕實跑通過，ELF比較未跑、產品未整合。多次預期adbd重啟與APEX退出次數警告並存，此輪不當clean boot。約58分54秒時仍無boot完成，實讀UID2000後正常關閉exit0；不是App／JNI／遊戲或API34整組資格。

同AVD另輪cold boot改為單次stock adbd Root會話，實讀API34／ARM64／Enforcing／同boot UID0後，原查詢baseline與直接查詢diagnostic均實際完成ELF載入／呼叫／卸載及snapshot／detach核對；直接查詢普通budget fixture亦5/5／exit0，含三項預期UNKNOWN且確認收容。baseline的SELinux樣本約7585ms，direct約13ms，但兩者皆通過且負載不同，不能當舊逾時根因證明。產品15s／2s未改、舊UNKNOWN保留；完整boot、普通App Root／JNI、遊戲與會話收尾仍分開待驗，見[比較紀錄](../research/selinux-status.md)。

同Root會話後段的共用fixture普通budget比較兩者皆exit1：direct達完整ELF lifecycle及四階段但未於期限內確認worker reap，判Refused；baseline為兩階段UNKNOWN／已收容。前段成功不升格穩定資格；停止新增boot負載下loader測試。PM已掃完258項並重新解壓前輪未完成的Trichrome，完整boot仍待核對；詳見上述比較紀錄。

只讀Trichrome FD樣本另證實gzip及`.apk.new`輸出位置持續增加（輸入3.35→6.81MB／總58.7MB，輸出9.44→16.78MB），尚未完成正式APK。因而保留同一boot，以精確pidfd host guardian接手總7200秒觀察，原3600與handoff分開留存；原Root收尾時點及產品15s／2s不變。沒有改guest資源、映像或安全設定，boot／App／遊戲與最終關機仍待驗；見[同次開機觀察](API34_ARM_LINUX_RESEARCH.md)。

上述同boot的7200秒上限輪實際約119分5秒正常收尾，QEMU／gdb exit0、無收容訊號；最後UID2000／Enforcing／API34／ARM64／同boot，boot flag仍空。Trichrome與Chrome已記正式package code path更新，WebView後進入資料準備，但未取得完整boot／PM／AM穩定證據。擬10800秒交接被安全時間窗拒絕，沒有實際接手；24檔冷備份與原SDK四SHA另核，低記憶體時只停止專用WSL。新排程、研究APK及owner viewer均僅準備，產品九組狀態不變。

## 2026-11-10：同0.5.2／API35／157首輪及遊戲重啟

156.1正常OFF後，以合法完整原簽章splits正常升級157.0/code1793360009，PM逐份SHA、同0.5.2 APK及原28份歷史再次核對。經正常設定切回繁體並重新進入本人帳號後，PID10899/start264686正常App新同意／完整journal，兩頁名稱、庫存完整紀念長字、兩頁真正離屏返回及OFF還原已觀察；中途OFF snapshot保留原時序，稍後ON_COMMITTED與ready／ON獨立核實，不重送載入。

正常遊戲重啟至13405/start314334，未確認及舊status實際拒絕後才新同意、載入，兩頁／庫存長字／離屏返回與OFF再次驗。各輪原28／29份attempt SHA不變，新完整journal保留，總30份；最終ready／enable0／control OFF，165份thread TracerPid讀值均0、adbd UID2000。同0.5.2的API35／156.1及157現都有新程序分項，156.0接續重驗；探險更長名字縮字、OS／長時間及API31／34仍未通過，見[本版紀錄](PRODUCT052_FONT_QUALIFICATION.md)。

## 2026-11-10：0.5.1探險字型回歸，另建0.5.2驗收

新index5／API35／x64-libnb／精確156.1，0.5.1/code16正常App完成單次載入。庫存最長三週年杯子蛋糕金苗已完整顯示，真正離屏返回仍完整；探險短名卻縮小並截斷，重開列表仍在，判為未通過。正常App OFF後兩頁原文／大字與庫存原截斷均已還原；原25份attempt SHA不變，新第26份完整journal保留，adbd回讀UID2000。沒有把waiting-cards或庫存單頁當整組通過，見[失敗紀錄](PRODUCT051_FONT_CANDIDATE.md)。

接續0.5.2/code17依runtime card class保留庫存12點下限、探險／詳細頁恢復先前75%下限，精確守門未變。既有host policy與必要完整原簽章建置通過；只在正常OFF／退出遊戲後更新新index5，PM SHA及原26份歷史不變。本版在API35／156.1的PID6775/start192759與正常重開8789/start226079各自有兩頁名稱、庫存完整紀念長字及OFF原文／字型還原；兩頁真正離屏返回已取得對照，舊確認／status實際拒絕、新同意與各自完整journal另核。原26／27份歷史逐份不變，總28份；最後control OFF、enable0、thread TracerPid均0、adbd UID2000。首輪面板收合截圖不算探險返回，另以新程序末排公車苗往返補證；探險更長名稱縮字、OS／長時間及其他組合仍未通過，見[本版驗收](PRODUCT052_FONT_QUALIFICATION.md)。

## 2026-11-10：本人主機重開、Linux隔離CPU實跑

Windows新boot實際04:58:25，WSL3.0.3／VMP已核；指定`SeedLens-TCG-Linux`以明確WSL2匯入exit0並實際Ubuntu24.04.5。官方SDK及同V2 fixture的14檔大小／SHA在Linux全數吻合。新ARM64 Linux AVD的預設TCG實際5 pass／2 SIGSEGV fail，父程序收容並繼續；單指令TB同原件實際7 pass／0 fail，兩輪正常power-off、host exit0。Linux沒有修好預設TCG的相鄰序列，CPU正例也不是Android API／App／產品通過。新index5關閉、原四台及台中未操作；完整Android及後續資格仍逐層另驗。見[本輪實跑](API31_LINUX_HOST_RESEARCH.md)。

其後完整Android首輪因未格式化data／keystore資料庫失敗，指定console正常關閉exit0；另建ext4／encrypt data後，第二輪成功完成原廠metadata加密及post-fs-data，但12分12秒時Linux host實際SIGSEGV／exit -11，ADB仍offline，非逾時或正常關閉。TCG單執行緒與no-chain自有fixture各仍5 pass／2 fail、正常power-off，沒有修好序列。後續同guest的gdb診斷仍分開記錄，不把debugger stop／exit0當Android通過；未裝Root、App、遊戲或產品，九組矩陣不升格。

修正gdb設定後實際捕捉主ELF+0xd58f91 null read；GLDirectMem關閉與2GiB比較仍同位置失敗，後者對應GPA低於4GiB，未證明位址截斷根因。再以自有CPU guest觀察到初始mapper固定回false/null，顯式`-accel off`也相同。新增限Linux研究host的software-selection helper：錯marker仍原stub、錯exe保留原enum、無原函式exit86；正確目標選到實際TCG mapper，自有CPU單指令7/7及正常關機，預設仍5/2。helper不進APK，實際Android／App／Root／遊戲另驗，沒有把研究host修改算原廠或實體ARM64通過。

有helper／單指令TB的完整guest後續取得online ADB，實際Android12/API31、ARM64-only、NativeBridge0、Enforcing；原廠adbd Root重核實際UID0後，只跑自有fork context。第二輪正常mode0實際UNKNOWN未還原，整體exit1；沒有繼續supervised loader或普通App／遊戲。30分鐘仍無system_server／boot完成，由本輪pidfd收容，不能記正常關機或unroot完成。V3自有CPU診斷亦修正handler返回可能讓重試exit0的誤計：修正版預設5/2、單指令7/7，各有真實NULL-fatal控制及正常power-off。所有API31遊戲列仍未通過，來源與限制見[完整紀錄](API31_LINUX_HOST_RESEARCH.md)。

## 2026-11-09：WSL runtime已安裝、VMP要求本人重開

本人表示現在可操作並完成UAC後，PowerShell helper被本機Restricted原則拒絕（事件4100），未執行MSI。改以Microsoft原生MSI與Windows DISM直接操作，沒有改ExecutionPolicy。WSL3.0.3 MSI實際exit0、log0、CLI另回版本3.0.3.0；僅VMP enable作業實際exit3010，日誌確認NoRestart抑制重開。WMI雖回VMP InstallState1，仍待本人安排主機重開；WSL1元件未另啟用。新distro不存在、index5與研究AVD關閉、研究埠無listener，沒有Linux／新Android／App／Root或產品資格。私人狀態已保存，不重跑已成功安裝，重開後先核新host boot再繼續。詳見[Linux安裝進度](API31_LINUX_HOST_PREPARATION.md)。

## 2026-11-09：Linux方案已授權、材料已核、安裝待本機UAC

使用者同意新WSL2範圍後，三份固定官方下載的大小／雜湊皆吻合；Microsoft MSI的Authenticode實際Valid、ProductVersion3.0.3.0。官方API31 ARM64 rev11映像及自有V2 initramfs共14檔完成私人intake與逐檔SHA清單，沒有複製既有VM／登入資料／憑證。管理員安裝helper僅通過Windows PowerShell5語法解析；UAC要求最後回傳1223／取消，helper尚未開始、未安裝runtime或變更Windows元件／建立distro，沒有主機重開。WMI回報VMP與WSL optional feature均停用。這是實際準備結果，不是Linux／Android／產品通過，九組矩陣不變。詳見[Linux準備紀錄](API31_LINUX_HOST_PREPARATION.md)。

## 2026-11-09：ARM64後端自有initramfs CPU比較

新index5完成0.5.0／156.1回歸並OFF、正常關閉後，同已核准空白ARM64研究AVD使用私人自有initramfs override，官方SDK ramdisk SHA未變。單獨SEVL／plain與tagged store等5項實跑通過；加入SDK fault附近向量序列後，V2實際5 pass／2 SIGSEGV fail／0 skip，父程序收容後正常power-off。只改`-singlestep`的同V2原件實際7 pass／0 fail／0 skip，正常power-off且host／兩埠消失。不是Android App或產品資格，也未測試故意alarm逾時。後續官方原ramdisk完整Android越過先前keystore位置至zygote，但hostGL host退出未得正常ack；SwiftShader另輪實際exit0xC0000005，未到online ADB／實際API／App。兩輪不算正常關閉或相容通過；目前研究host／supervisor與埠均消失、index5亦關閉，原SDK ramdisk SHA不變。來源、產物SHA與有限例外位置見[CPU研究](API31_ARM64_CPU_MEMORY_RESEARCH.md)，下一個[Linux host提案](API31_LINUX_HOST_PROPOSAL.md)尚未授權或執行。

## 2026-11-09：同0.5.0／156.1同帳號OS回歸

正常OFF並關閉再啟動同index5，新boot984fe73b-9a82-41cb-abdd-f05bdbb8de18、實際API35／libnb／原Permissive、精確156.1及同0.5.0 APK SHA再次核對，登入保留。原24份attempt SHA不變；新PID1967/start4003／UID10066實際拒絕未確認啟用與舊status，新同意後才完成本程序完整journal。實際兩頁名稱、庫存紀念長字縮小／首排離屏返回、探險末排真正離屏返回及正常App OFF原文／字型還原已觀察，32/80。frame13為切頁動畫，不作穩定畫面證據；新公車苗名完整顯示不等於已確認長名縮字。最終control OFF／156.1／ready／enable0、178份讀到的thread TracerPid均0，adbd UID2000；原24份逐份SHA不變，新第25筆journal SHA442f1fcfa9dec5855e7beba3ed489da33a1bf7782c6298939a92e9c6ea3076bb。API35三版現各有同0.5.0首輪／遊戲重啟／OS分項；探險更長名稱縮字、長時間與API31／34仍未完成，見[本版156.x回歸](PRODUCT050_GAME156_REGRESSION.md)。

## 2026-11-09：同0.5.0／API35／156.1首輪與遊戲重啟

156.0正常OFF後，以合法完整原簽章base／ARM64 split正常升級精確156.1/code1793076318，保留本人登入。首程序3894/start48959完整新journal後，實際驗庫存名稱／紀念長字縮小及首排離屏返回、探險末排完全離屏返回與兩頁OFF，當次32/80。載入前既有探險卡片仍原名，重開列表後才更新；保留此限制，不以waiting-cards或ready替代所有卡片效果。

正常遊戲重開至6349/start125778，未重新確認／舊status分別實際拒絕；新同意後完成本程序完整journal，兩頁名稱、庫存縮字／離屏返回、探險末排真正離屏返回與兩頁OFF再驗，當次32/80。兩筆新journal SHA5e1a8fb973153d728188adf78c72644cac36550166248c3120663d10580fe2a0、7eefc34a864e3ad2057a24aeaf14b2f29aec24fc50ff6e8666db92db381afbea；各自原22／23份SHA不變，總24。最終control OFF／156.1／ready／enable0、178份讀到的thread TracerPid均0、adbd UID2000。同帳號OS回歸進行中；探險更長名稱縮字、長時間及API31／34仍未完成，見[本版156.x回歸](PRODUCT050_GAME156_REGRESSION.md)。

## 2026-11-09：0.5.0／156.0遊戲及OS重啟回歸

本人處理結算並授權關閉後續同類提示後，同API35新遊戲PID7631/start201500完成未確認／舊status實際拒絕、重新同意與本程序完整載入；兩頁名稱／庫存縮字、探險首排真正離屏返回及OFF還原再次觀察，當次30/80。再正常關閉／啟動同index5至新boot da15de1a-1d01-4e2d-8b57-153da7c53091，PID1900/start2779完成新同意與本程序完整載入、兩頁ON／OFF及探險末排真正離屏返回，當次31/80。OS frame05僅核對中，未將該截圖列為舊status負例通過。兩筆新journal SHA98f4630bb57868c0212d67a5e081acd7e6dbfa9a36389988d90ac0330ca7f3db、4bef34e136e20e9be001394f9c28e4929e1e354860014fc83e2f34c2edd7fe69；各自原20／21份SHA不變，總22。最終control OFF／156.0／ready／enable0、187份thread讀值TracerPid0、adbd UID2000。各階段庫存基準分開記錄，探險長名縮字／長時間仍未完成，見[156.x同APK回歸](PRODUCT050_GAME156_REGRESSION.md)。

## 2026-11-09：同0.5.0／API35／156.0首輪回歸

本人完成156.0登入後，重新核對API35／libnb、精確156.0/code1792142832與同原簽章0.5.0；PID3804/start49157／UID10066由正常App確認並首次載入，完整七階段journal與新鮮同程序狀態。兩頁細分名稱、庫存長名縮字與首排完全離屏返回、探險首排完全離屏返回及正常App OFF原文／字型還原已實際比對，29/80不變。原19份attempt SHA不變，新增一筆35c3ed069eb16f8b47b1db0cefdcdfafd49330fcca8721d1bca7ffb9144f95e2，總20。最終ready／enable0／control OFF、209份讀到的thread TracerPid均0，adbd UID2000。正常遊戲重開至7631後遇本人既有種花結算，未載入新程序、待本人處理；重啟回歸與156.1本版UI尚未完成。探險更長名稱縮字、庫存最長名稱仍截斷的限制保留，見[同APK 156.x回歸](PRODUCT050_GAME156_REGRESSION.md)。

## 2026-11-09：0.5.0／API35／157同帳號OS重啟回歸

新index5先OFF並正常關閉，再啟動為新boot f41b9c04-8464-49bc-882e-5ea87def0bfc，同原簽章0.5.0 SHA、精確157.0與本人帳號。18份歷史SHA不變；新PID1948/start8264的未確認／舊status實際拒絕，重新同意後完成新完整journal。兩頁細分名稱、庫存長字縮小、探險末排真正離屏返回與正常App OFF原文／字型還原再次觀察；最終ready／enable0／control OFF、165份thread讀值TracerPid0，adbd UID2000。新journal SHA8758bbf120f9611178cacbe6d120a00f87d49432b8a4673e6cec339718c6affb，原18份不變、總19。探險長名縮字與長時間仍未驗，不移作其他組合通過；見[0.5.0紀錄](PRODUCT050_QUALIFICATION.md)。

## 2026-11-09：157原遊戲在API31／34獨立啟動失敗

完成API35分項回歸後依序關閉／啟動隔離機，實際API31／34的原簽章157.0各自正常更新、安裝後完整SHA相符，首遊戲程序分別4254／4305；兩者translator均回報原Unity+0x5e2760的SEVL未實作並SIGILL，發生在產品載入前。API31原16份研究attempt SHA不變／無產品attempt；API34沒有安裝Root或產品，資格拒絕保留。API34首輪hostGL boot無回應、指定正常關閉逾時後精確host收容，未啟動157；後輪SwiftShader才取得上述實際結果並正常關閉。兩平台SDK ramdisk SHA不變，原件與界線見[157平台啟動](GAME157_PLATFORM_STARTUP.md)。

## 2026-11-09：157.0原簽章來源、未知拒絕與0.5.0

新index5的Play當時未提供157更新；後續使用者指定AutoFarm已安裝版本，限定唯讀取得原簽章base／完整ARM64 split，核實157.0/code1793360009。未操作來源UI／遊戲／scanner／憑證或Root狀態，其餘原instance及台中未操作。0.4.1在新index5實跑未知版本拒絕，control OFF／無Lens mapping／無新attempt，16份歷史SHA不變，見[來源界線](GAME157_OFFICIAL_INTAKE.md)。

新增精確157 profile，三版完整來源重驗3 ELF／15 hook／3 veneer／14同布局／39破壞負例，Python16項通過。0.5.0/code15保留原簽章、新SHA與舊APK；預設與API31 qualification完整建置48／29／27／8／4檢查通過，API34 x64仍拒絕。新API35自有control fixture76項實跑通過，沒有改動遊戲或16份歷史紀錄。

0.5.0只安裝新index5。使用者本人處理157獎勵後，正常App對PID2033/start22615首次載入，完整七階段journal與新鮮157.0 status；實際兩頁細分名稱、花苗長字縮小／離屏返回、探險末排冰色三葉花苗完全離屏後返回同名、兩頁正常App OFF原文／字型還原已觀察。最長紀念名稱縮字後仍截斷，探險長字縮小尚未觸發；正常遊戲重開至PID5504/start188935後，未確認及舊status實際拒絕；新同意／新完整journal後再驗兩頁ON／OFF、紀念長字縮小與探險末排完全離屏返回。OS／長時間與其他平台未驗。原16份SHA不變，兩筆新完整journal保留，總數18；最後control OFF／157.0／ready／enable0、讀到的thread TracerPid均0，adbd UID2000。詳見[0.5.0分項驗收](PRODUCT050_QUALIFICATION.md)。

API31 ARM64 virt比較已到kernel／init，但keystore2反覆SIGSEGV、ADB offline，無實際API或App就緒證據；已正常關閉，未安裝Root／遊戲／產品，詳見[後端研究](API31_ARM64_BACKEND_RESEARCH.md)。下列較早階段材料不足與未執行敘述保留當時狀態，不覆寫最新結果。

## 2026-11-09：API35／156.1樣本兩頁、離屏返回與遊戲重啟

本人完成全部後續獎勵並回主畫面後，重新核對同API35／libnb／精確156.1/code1793076318／同原簽章0.4.1。PID10717/start267134具有完整持久journal與新鮮status，正常App重新同意再啟用；沒有追加attempt或重送載入。實際兩頁名稱、探險首排花苗完全離屏後返回同名、正常App OFF原名／字型還原均已比對。

OFF後正常遊戲重啟至PID14356/start423650。未重新勾選啟用、舊status分別實際拒絕；確認主畫面並重新同意後完成新完整journal，兩頁名稱／庫存縮字、探險真正離屏返回與兩頁OFF再次觀察。結束同PID／156.1／ready／enable0、control OFF，adbd UID2000；先前15份attempt（含UNKNOWN）逐份SHA不變，新增一筆後總數16。實際frame及journal SHA見[樣本回歸](API35_SEED_EXPEDITION_SAMPLE.md)。

156.0與156.1目前都已有探險離屏返回的畫面證據。**探險長名稱觸發縮字仍未覆蓋**；庫存最長紀念金苗名稱雖縮字，仍有省略號，保留此限制。OS重啟同帳號連續回歸、長時間及其餘Android／157仍未通過，不把本輪結果升格為九組完成。

## 2026-11-09：API35／156.0補齊未領回花苗離屏往返

使用者再次本人更換有花苗樣本的帳號。同原簽章0.4.1在API35／libnb的PID1974/start13925與正常重開後PID9010/start223817，從正常App確認並載入；實際觀察多類探險名稱、首排花苗完全捲出畫面後返回名稱仍相符、兩頁OFF原文／字型還原。新程序未確認與舊status實際拒絕後才重新同意。原12份歷史attempt（含UNKNOWN）SHA不變，兩筆新完整journal另存；結束control OFF／enable0／TracerPid0、adbd UID2000。

這次補的是156.0真正探險離屏返回的畫面證據。探險名稱目前都能完整容納，尚未覆蓋需要縮字的更長名稱；OS重啟同帳號前後與長時間仍未驗。本人處理既有種花結算／獎勵，沒有以領回或派遣製造測試樣本；帳號有自然狀態更新，不宣稱所有物品總量恆定。詳見[本輪樣本紀錄](API35_SEED_EXPEDITION_SAMPLE.md)。當時156.1已正常升級保留登入，首次載入完整但遇後續選獎勵彈窗，正常App OFF後待本人處理，尚不算156.1樣本畫面通過；後續本人處理後的結果見上節。

## 2026-11-09：新增157時的階段紀錄，必要範圍擴為九組

使用者補充157已釋出，要求加入功能驗證。最新必要範圍為Android12/API31、14/API34、15/API35 × 156.0、156.1、157；[九組矩陣](ANDROID12_15_GAME156_GOAL.md)是目前完成條件，以下較早的四組／六組敘述保留歷史範圍。

新增當時157尚未從官方來源取得精確Android versionName/code、完整splits、簽章、ELF／metadata，沒有profile或任何裝置通過結果。現有0.4.1只有156.0與156.1精確profile，未知版本維持原顯示；不得沿用舊偏移或放寬NativeBridge。完成既有156.x分項驗收後，才在已授權新index5從官方Play取得157，先驗未知版本拒絕，再進隔離研究與新版本原簽章產品；不同交付bytes必須新version/code，最終九組以同一APK逐組重驗。

| 157必要組合 | 目前狀態 |
|---|---|
| API31／157（精確code待取得） | 未取得、未安裝、未驗；156.x在既有x64 image的SEVL失敗仍保留，不能跨版推論 |
| API34／157（精確code待取得） | 未取得、未安裝、未驗；x64產品資格仍拒絕 |
| API35／157（精確code待取得） | 未取得、未安裝、未驗；沒有把API35／156.x部分結果算為157通過 |

目前新樣本帳號由使用者本人完成156.0登入，boot `072e4811-b253-460d-b471-a318cd4bf015`。既有12份產品／研究attempt在OS重開後SHA不變，control保持OFF；尚未在本次boot啟用產品，不能算OS重啟再啟用通過。探險列表實際捲到底目前只觀察到禮品與水果，未觀察到未領回花苗；已請本人確認花苗樣本，沒有點擊領回／派遣，也沒有把禮品的捲動算成花苗重用驗收。帳號與原始截圖只留ignored私人資料夾。

API34後續三次stock boot的圖形比較已完成：156.0在SwiftShader、156.1在host OpenGL分別於原Unity的SEVL SIGILL，均在產品載入前；取消首輪未完成安裝、確認恢復後才提交新156.1更新。未安裝Magisk或產品，詳見[API34研究](API34_ISOLATED_RESEARCH.md)。當時獲准的[API31完整ARM64 guest後端研究](API31_ARM64_BACKEND_RESEARCH.md)仍未boot成功；後續virt到達kernel／init但App未就緒，不能新增ARM64實機或遊戲通過欄。

## 2026-11-09：API35／156.0實際畫面與新增API34範圍

使用者確認156.0登入完成後，同一原簽章0.4.1／SHA `815de868e747111c9e9739ea9987337c53441e10a15e585d2192cecab4741cce`在新index5 API35／libnb分別以PID2274/start17271與重啟後PID6657/start317279完成正常App確認／載入、兩頁名稱ON／OFF、花苗長字縮小及捲動重用。新程序未確認啟用與舊status均實際拒絕；重新確認後兩頁再次ON／OFF。花苗數維持356，未領回／派遣或改物品。原UNKNOWN及七份研究紀錄SHA不變，新兩筆完整journal保留；adbd恢復non-root後正常關閉index5。

兩版API35目前都缺探險長名稱及真正離屏重用樣本，OS／長時間另列未驗。使用者後續要求Android12／14／15與兩版遊戲共六組；新API34 x64 AVD及私人Magisk31.1 Root研究已明確確認，官方image rev14已安裝並完成stock boot，實測API34／libndk_translation／Enforcing及自有ARM JNI baseline；後續能力研究中。產品x64的API34仍拒絕，須先驗平台與失敗收容；不能由API34歷史Libra ARM64結果推論新x64通過。詳見[六組條件](ANDROID12_15_GAME156_GOAL.md)及[0.4.1分項證據](PRODUCT041_QUALIFICATION.md)。

## 2026-11-09：原生ARM64 API31研究入口補強（尚未部署）

自有ARM64 JNI研究App升至0.0.2/code2、保留原簽章。載入fixture前核明確expected API／Java實際API、普通App UID、64-bit process／主要ARM64 ABI及Java平台kernel uname `aarch64`；載入後再核native實際API，才啟動thread。研究建置保留version目錄，拒絕覆寫。Java/dex／簽章／stored ARM64-only libraries／16KB封裝與配對digest已查；ARM64 root verifier、context、supervisor及platform test executables均編譯通過，未裝置執行。原產品0.4.1未變，新裝置操作範圍仍待指定，不能新增原生API31通過欄。SHA與後續條件見[ARM64研究準備](../research/arm64-jni/README.md)。

## 2026-11-09：API31原遊戲啟動缺口與自有ARM指令對照

官方API31 x64 AVD本輪cold boot仍為API31／libndk_translation／Enforcing，普通App su-M通過；同一原簽章0.4.1及精確156.0完整splits已安裝。原遊戲在透視鏡載入前Unity SEVL處SIGILL，沒有product attempt。獨立無Root ARM-only probe 0.0.2的baseline（含相同signal／alarm設定）通過，SEVL及SEVL＋WFE各在新程序SIGILL；同一APK於API35/libnb三模式均返回。16份API31歷史attempt SHA不變；恢復adbd non-root並正常關閉AVD。不能由先前JNI canary或安裝成功宣告這個API31 image可運行遊戲。本機ARM64 AVD提案已因官方frontend架構限制撤回，待指定新的原生目標；原件與SHA見[啟動指令界線](API31_GAME_STARTUP_BOUNDARY.md)。

## 2026-11-09：原簽章0.4.1與API35／156.1產品畫面（進行中）

使用者指定D槽搜尋後，已取得並驗證原產品簽章與兩版遊戲原簽章APK；材料不再缺。新增明確signed `-Api31Qualification`，預設仍API35，API32與所有精確守門保留。0.4.0未安裝且原件保留；修正動態標題後使用0.4.1/code14／SHA `815de868e747111c9e9739ea9987337c53441e10a15e585d2192cecab4741cce`，只安裝新index5。

首筆ATTACHING未完成exit44／UNKNOWN保留；新程序保持前景後，正常App su-M完成完整journal及啟用。實際花苗名稱／長字縮小／四次捲動重用、未領回黃色花苗→黃色金幣苗、兩頁正常App OFF原文／字型還原已觀察，花苗數356不變。再重啟新PID，舊consent／status拒絕，重新確認後兩頁ON／OFF與花苗捲動再次通過；原UNKNOWN及七份研究attempt SHA不變。探險僅一筆花苗，長名及離屏重用仍待樣本；API31／156.0及OS／長時間待後續。不可把這個部分結果寫為四組通過。詳見[0.4.1分項證據](PRODUCT041_QUALIFICATION.md)。

## 2026-11-09：Google套件後API35普通App載入回歸

- 使用者授權後，只在新MuMu index5由原廠小工具安裝器安裝Play／GMS／GSF，記錄實際版本／APK及cert SHA；商店到登入頁，登入由使用者完成，未取得指定遊戲。API35／libnb／原Permissive不變，普通App su-M再驗通過。見[Google套件紀錄](API35_GOOGLE_INTAKE.md)。
- 新研究client0.0.5／carrier0.0.7（同lab簽章、新版本）重用原probe0.0.7，普通App UID10052自行su-M執行自身PM runner。正常JNI／全部負例／journal／90秒FINISH通過；另一新程序timeout實際42／END UNKNOWN／精確退出；再一新程序正常完整回歸通過。tmp runner副本14、錯API參數instrumentation1及PM-path／stale-start6／5均拒絕。
- 前四份attempt SHA不變，三份新attempt保留，無probe存活；adbd恢復2000後普通App Root再驗。研究App結果不是遊戲／產品支援，四組仍未驗，原簽章與遊戲材料待補。詳見[API35普通App研究](API35_APP_ROOT_FLOW.md)。

## 2026-11-09：API31 Java／native候選接線（未安裝）

- 普通App研究路徑實測後，將Java與native接上同一`-Api31Candidate`開關；只允許unsigned candidate。預設Java常數false／native OFF，API35資格不變；API32及不精確遊戲版本仍拒絕，native bridge／digest／prologue／runtime metadata守門保留。
- 兩種完整建置及29/27/8/4 JVM與封裝檢查通過。Compatibility新增編譯flag核對後各35項通過，對兩份實際App classes核對flag且相反flag負例均拒絕。兩種CMake cache／封裝host marker與Java一致；API31簽署路徑實際pre-build exit1。
- 新unsigned候選SHA、來源與歷史分層見[候選整合](API31_PRODUCT_INTEGRATION.md)。未新簽署／安裝／交付產品，四組遊戲全未驗。使用者已授權在新API35隔離機安裝必要Google套件，來源／實際安裝結果後續記錄；登入仍由使用者完成。

## 2026-11-09：普通App → su-M → PM研究loader完整API31路徑

- 新研究client0.0.4/code4內嵌精確SHA的x64 PIE，PM安裝後從自身nativeLibraryDir執行。Java核canonical path／digest，native重核精確client PM位置、祖先owner/mode及原probe／host守門；同bytes tmp副本實際exit14拒絕。
- 已授權API31 Root AVD新cold boot中，普通App UID10148自行呼叫PATH su-M，完成PM-path／stale-start負例（6／5），再一次正常JNI／其他負例、完整journal及90秒FINISH。載入命令由普通App發起，不是ADB代執行Root。
- 另一新程序由相同普通App路徑故意timeout，確認42／END UNKNOWN／精確target退出；之後新程序正常完整回歸。client不強殺in-flight loader、不自動重送。13份前輪attempt SHA均不變，原四台／台中未操作。
- 這是自有probe的完整普通App載入路徑，不是產品／遊戲／原生ARM64驗收。四組遊戲仍未驗，產品原簽章與遊戲材料尚缺。SHA與角色邊界見[普通App路徑](API31_APP_ROOT_FLOW.md)。

## 2026-11-09：已授權API31 Magisk Root及同domain研究

- 使用者調整條件並明確授權只替API31隔離AVD安裝Root。官方Magisk31.1 APK／同版本AVD patch，私人ramdisk override與冷備份；共享SDK ramdisk SHA不變。標準setup後關閉Zygisk並正常重啟，確認API31／libndk_translation／Enforcing／modules空；原四台與台中未操作。
- 普通App UID10148實測PATH su-M及/debug_ramdisk固定入口均exit0、uid0、u:r:magisk:s0、同boot且mount namespace與PID1相同。產品可沿用原su-M，不需fallback。初始未完成setup的IOException保留。
- Magisk domain十類supervisor實跑exit0。原probe0.0.6有兩筆CALLING前exit44與一筆timeout入口拒絕，全部保留UNKNOWN、不重送；另一新程序JNI／負例與90秒FINISH通過。
- 自有fixture每增量查時鐘導致常停在clock_gettime；probe0.0.7以有界batch降低時鐘頻率，產品orig_rax／user-context與thread守門不變。新carrier0.0.6精確綁0.0.7；在Magisk domain實際timeout取得exit42／END UNKNOWN／精確程序退出。普通App Root與adbd發起的Magisk canary分層記錄，不稱產品整個App載入已驗。
- API31 Root變更不再待批准；產品原簽章與兩遊戲完整splits仍缺，四組遊戲仍未驗。完整SHA、失敗歷史與最終回歸見[Root階段](API31_MAGISK_RESEARCH.md)。

## 2026-11-09：API31 native候選整合與兩平台dispatcher回歸

- 已把API31 adapter移至共用native來源，新增依實際API／完整SDK property／精確bridge的dispatcher；預設API35/libnb不變，只有明確unsigned native候選可包含API31/libndk_translation。Java仍拒絕API31/32，候選簽署實際pre-build exit1；未交付或安裝產品APK。
- 候選ON／預設OFF兩種完整建置均通過Compatibility28、InstalledNative29、GameSession27、APKLayout8、PairedDigest4、雙ABI native與Java/dex/16KB封裝。實際APK與cache核對沒有候選設定外洩。
- API31／Enforcing以carrier0.0.4、API35／原Permissive以carrier0.0.5各完成與產品相同dispatcher的真App namespace／ARM JNI／版本與其他負例、七階段journal、正常FINISH及程序退出；同一probe0.0.6 bytes不變。API31正常App Root仍缺，API35新boot正常App su -M再次通過。
- API31實跑兩份policy fixture各51項；原生ARM64僅編譯。兩台舊UNKNOWN核對保留，先後正常關閉新隔離環境；沒有原四台／台中操作、遊戲或登入。**四組遊戲仍全部未驗**。SHA、版本及證據邊界見[候選整合](API31_PRODUCT_INTEGRATION.md)。

## 2026-11-09：API31真App canary、實際收容缺陷修正與新API35

- 使用者同意兩項後，建立repo外lab key與新空白MuMu index5 Android15。研究簽章與產品原簽章分開；產品未新交付，四組遊戲驗收仍全部未完成。
- API31／Enforcing上，已簽署probe0.0.6與carrier0.0.1實際通過PM host、真ClassLoader／bridged namespace、ARM JNI四值、版本／key／缺library及symbol負例、worker生命週期、七階段journal及正常FINISH。不是正常App Root或遊戲通過。
- 真App timeout首次exit43未確認收容，保留UNKNOWN。多執行緒ptrace非leader fixture重現舊supervisor順序問題；先回收本地worker再觀察target pidfd後，10類fixture於API31及新API35實跑通過。API31另一新App timeout確認exit42／END UNKNOWN／精確程序退出，再於另一新程序正常JNI及FINISH通過，舊attempt未清除／重送。
- 新API35實際x64/libnb、原Permissive、內建KernelSU3.2.5；僅授權Root probe。真正App UID10052執行su -M exit0／uid0／同boot、mount namespace與PID1相同。後續同probe0.0.6配新carrier0.0.2完成真App ClassLoader/JNI與負例、七階段journal、正常FINISH；另一新程序timeout確認exit42／UNKNOWN及精確退出。遊戲仍未驗。
- 共用修正完整unsigned candidate建置通過26/29/27/8/4 JVM／封裝檢查與雙ABI native編譯；沒有新產品APK安裝或版本覆寫。細節、SHA與待取得材料見[本輪隔離研究](ZHUBEI_LAB_20261109.md)。以下各「待確認／未載入」保留為先前階段紀錄。

## 2026-11-09：持續目標與API31 PM研究準備

- 使用者要求持續至Android12/API31與Android15/API35、遊戲156.0/code1792142832與156.1/code1793076318四組成功可用；[驗收條件](ANDROID12_15_GAME156_GOAL.md)逐組要求真實兩頁、縮字、捲動重用、OFF及遊戲重啟後重新同意。**目前沒有新增任何遊戲通過組合**。
- 新PM研究runner及probe0.0.6／carrier0.0.1未簽署建置、stored/16KB與canary→host→runner配對通過；新host精確版本由manifest生成。無明確key／憑證則簽署入口拒絕，不搜尋其他repo的key；沒有簽署或安裝APK。
- 同一已授權API31 AVD的新boot，最終runner SHA `531e9c0f9492171f00d841660e66ca6822ae233e783fb623a938bac729102642`實際通過7項pre-attach拒絕；無attempt建立，錯套件zygote PID/start／TracerPid0保持。這不是正常載入或JNI／timeout新backend正例。
- 自有shell子程序降至UID10000後無法再執行stock su；不把這個替身子程序當真正App domain已驗，也不直接移除-M。產品正常App Root資格仍缺。
- PM載入／真ClassLoader／JNI／新runner未知呼叫收容尚待研究簽章與實測；Android15新空白MuMu index5方案待確認。原四台及台中裝置未操作。詳見[更新的API31研究](API31_AVD_RESEARCH.md)。

## 2026-11-09：真正API31官方AVD／Enforcing原生隔離驗證

- 使用者明確同意後安裝官方image package.xml rev14與emulator37.2.13，建立`SeedLens_API31_x64`（2vCPU/4096MiB，獨立D槽資料，顯式serial emulator-5580）；WHPX檢查成功。實際native API與property均31，x86_64、libndk_translation.so、kernel5.10.185、SELinux Enforcing。未新增driver或重啟host。
- 原廠adb root可用，但su實際拒絕`-M`。沒有把adb root當成產品Root契約已驗；沒有安裝任何Root／顯示模組、關閉SELinux或改property。
- 以下是在該API31 guest**真正執行**、exit0：監督收容7類，journal85項含6個crash點，控制／狀態68項，真overlay syscall15例，GPR/XSTATE/red-zone call15例；另有命名／identity、canary identity7、ZIP正2負28/SHA2。全部使用自有fixture／fork child，無遊戲操作。
- native runtime API31及API32/35不相符、031格式拒絕在attach前實測；非法PID正確拒絕，不稱載入成功。沒有拿compile-time assertions當成裝置能力案例。
- 真mapped ART／native loader／native bridge／libndk_translation經pull前後SHA比對再查export，確認缺少IsNamespaceNativeBridged與NativeBridgeGetTrampoline2。依Android12固定AOSP介面新增**隔離**API31 adapter，使用opaque/raw namespace成對查詢、實際load的bridged旗標及四參數trampoline；不猜private pointer/layout、不force-load、不放寬產品守門。
- API31及原API35研究host都編譯通過；**新API31 adapter尚未載入真App**，沒有ClassLoader／JNI canary通過結論。未簽署／安裝研究APK、Lens或遊戲，沒有登入。
- 結束確認沒有研究／遊戲套件或fixture程序殘留，Enforcing不變；adbd恢復non-root後正常關閉這台AVD，資料／fixture／receipt保留。這是平台測試交還，不是遊戲重啟、OS重啟或長時間產品驗收。
- 原始receipt與平台二進位僅在ignored `.tools/lab/`；來源、SHA、逐層結果與下一步見[API31研究紀錄](API31_AVD_RESEARCH.md)。原四台與台中裝置沒有guest操作。

## 2026-11-09：竹北接手、研究工具修正與隔離環境

交接來源`60ba00d1ffc0e92b3b56b3eecaa4b7759364a29b`；private remote與recursive pins核對完成，乾淨clone後建立`codex/zhubei-android12-compat`。完整盤點及具體操作範圍見[本輪接手](handoffs/2026-11-09-zhubei-intake.md)。

- 在本機重跑Python profile9；candidate的Compatibility26、InstalledNative29、GameSession27、APKLayout8、paired digest4通過。雙ABI native、Java/dex及16KB封裝exit0。
- 本輪交接來源unsigned candidate SHA256：`5cde60aec6330b8cce99ddf64373d2dc6093956ba997b3883be55934db622c49`，不供安裝／交付。Native測試只有編譯。
- 研究工具修正`420596b`：ARM JNI及x64 canary以native runtime API核對明確expected API，移除固定34/35參數；API31僅研究准入，API32／不相符／格式錯誤拒絕。22項compile-time selection assertions在ARM64及x64各通過；兩研究loader、x64 host與故障fixture編譯exit0，**尚未裝置執行**。產品x64/API35及libnb守門不變。
- 研究binary SHA256：ARM JNI `dd5ceff5a0a16f62736f9b5189d9c9096ccfe7557e39430d47551da8c2763e78`；x64 loader `319b3449d9b1888543673f968fdf36a0383efc441052123fe97f40e8e994c536`；x64 host `e74942bd0edafb6e94fc7a81f432260f0d5715efdc152e0062cb84357e37e30b`。這些是本機來源產物，沒有簽署或安裝研究APK。
- 使用者明確同意後，只在新確認空缺的MuMu index4建立`SeedLens-Isolated-A12`，2vCPU/4GB，空白12.0原廠base；由CLI現查到loopback端點後才唯讀查該instance。
- 實際`ro.build.version.sdk=32`、release12、x86_64、libnb.so、kernel`5.4.32-perf-gda349bfae95e`、SELinux原為Permissive、Root設定未開。**不符合必要API31**，立即停止該路線並關閉新instance，保留資料；未安裝probe／遊戲、未開Root或改SELinux。
- 未連線台中Libra/Virgo或本機既有四台的Android系統，未讀取／複製scanner、token、帳號session，未重啟host。四台既有instance未改動。

### 目前組合矩陣（不得跨列推論）

最新新增API35／157.0及0.5.0結果見本頁首節與[九組矩陣](ANDROID12_15_GAME156_GOAL.md)；下表保留156.x各原APK的分項證據，不能移作0.5.0重驗結果。

歷史產品兩列均為0.3.1/code12，同SHA`e6262ccdbe50314ebe80063c67943e59a3cae4b5cc9dbae9059197849d2eb284`；本輪沒有重新操作它們。

| 平台／精確遊戲 | Root／SELinux | 平台／canary | 花苗及未領回探險名稱、縮字、OFF | 捲動重用／遊戲重啟／OS重啟／長時間 |
|---|---|---|---|---|
| ARM64/API34/156.1 code1793076318（歷史Libra） | 既有Magisk，provider版號本輪未量測／Enforcing | 歷史context、supervisor、真JNI已驗 | 同0.3.1兩頁已驗 | 0.3.1獨立捲動紀錄待補／遊戲重啟已驗／未驗／未驗 |
| x64/API35/libnb.so/156.1 code1793076318（歷史Virgo） | provider版號本輪未量測／Permissive | 歷史namespace、JNI、故障fixtures已驗 | 同0.3.1兩頁已驗 | 本版獨立捲動紀錄待補／新程序重新同意已驗／未驗／未驗 |
| 原生ARM64/API31/156.1 code1793076318 | 尚無確認目標 | 研究工具已編譯，裝置未驗 | 未驗 | 全部未驗 |
| 官方AVD x64/API31/libndk_translation.so／156.0 code1792142832 | 新授權Magisk31.1，普通App su-M／PID1 mount view已驗；Zygisk OFF／Enforcing | 真App JNI／ClassLoader／PM載入／timeout及10類supervisor已驗；原遊戲SEVL SIGILL，自有0.0.2 probe含相同alarm基準通過、SEVL失敗 | 原簽章0.4.1同APK已安裝但未啟用；遊戲尚未到登入，無product attempt，不算產品通過 | 全部未驗；Root環境正常重啟另記，AVD已關閉 |
| 官方AVD x64/API31/libndk_translation.so／156.1 code1793076318 | 同上，另次cold boot普通App su-M再通過／Enforcing | 原簽章完整splits正常升級；首程序Unity SEVL SIGILL、後續系統另記SIGSEGV，同0.4.1 SHA未變 | 未啟用產品，無product attempt，未完成登入；未驗 | 全部未驗；16份研究attempt保留，AVD已正常關閉 |
| 新MuMu index5 x64/API35/libnb.so／156.1 code1793076318 | 內建KernelSU3.2.5，正常產品App su-M已驗／原Permissive | 10類supervisor、普通App PM loader與JNI／timeout已驗；0.4.1遊戲載入／同程序再啟用及新程序已驗，首筆UNKNOWN保留 | 同0.4.1兩頁名稱／OFF及庫存縮字已驗；最長庫存名仍截斷，探險長名縮字待樣本 | 花苗重用及探險真正離屏返回已有畫面／新程序重新確認再啟用、兩頁OFF再驗／OS未驗／長時間未驗 |
| 新MuMu index5 x64/API35/libnb.so／156.0 code1792142832 | 同機KernelSU3.2.5，正常產品App su-M已驗／原Permissive | 原簽章完整splits及profile已核；本人登入後0.4.1載入及新樣本兩程序已驗，歷史UNKNOWN不變 | 兩頁名稱／OFF、庫存長名與縮字已驗；探險長名縮字待樣本 | 花苗重用、探險真正離屏返回及遊戲重啟／重新確認再啟用已驗；OS／長時間未驗 |
| 新官方AVD x64/API34／156.0及156.1各有獨立啟動 | 未安裝Magisk／Enforcing；沒有產品 | 自有ARM JNI baseline通過、SEVL模式SIGILL；排查圖形環境後兩版原遊戲各自於Unity SEVL SIGILL，發生在產品載入前 | 產品x64 API34仍拒絕；兩頁未驗，不算通過 | 全部未驗；來源、取消安裝與GPU比較見[API34研究](API34_ISOLATED_RESEARCH.md) |
| 新MuMu12.0/API32/x64/libnb.so/無遊戲 | Root關閉／原Permissive | 只量測OS；不符合API31 | 未驗，未安裝Lens | 全部未驗，已關閉 |

至少兩Android及兩遊戲版、包含真API31的完成條件仍未達成；編譯、API範圍、安裝及waiting-cards不替代兩頁實際驗收。

## 2026-11-09：竹北交接乾淨建置（非裝置驗收）

- 從來源 checkpoint `f368cea` 建立無 ignored cache／私人檔案的乾淨 clone，重新取得 pinned submodules。
- Python profile測試9、Compatibility 26、InstalledNative 29、GameSession 27、APKLayout 8、PairedDigest 4通過；雙ABI native、Java/dex及unsigned candidate封裝完成，exit0。
- Candidate SHA256：`37c8c992acf60d2f8179e6bae6b2a3014db1335e871113a637fe7e2bb135c527`；NOT_FOR_INSTALL_OR_DELIVERY，未簽署／安裝／覆寫舊APK。
- Native測試執行檔僅編譯，本輪未操作任何裝置，不新增第二遊戲或Android12/API31通過證據。
- 使用者新增API31為必要開發／實際驗收範圍，轉交竹北隔離環境；見[交接](handoffs/2026-11-09-zhubei-takeover.md)及[提示詞](ZHUBEI_PROMPTS.md)。

## 2026-11-08 23:29–23:48：同一0.3.1重開後再啟用

- 本輪沒有重建／覆寫APK，兩台仍為同SHA的0.3.1/code12及遊戲156.1。
  各自建立新owner維護pause、核pending空、原scanner SHA、私人App資料與attempt備份
  SHA及root-only owner/mode。沒有清除舊UNKNOWN或沿用先前載入同意。
- Libra正常遊戲重開29467/start21011096→20077/start21183908，先確認新程序沒有Lens
  mapping，舊status不算新ready。正常UI重新確認並啟用一次，同程序七階段journal完整；
  實際探險與花苗頁名稱／縮字可見，OFF後兩頁原名與字型還原。
  私人ON PNG尾碼1794152008500993800、1794152029584634000；OFF尾碼
  1794152080457361100、1794152103031453300。23:35解除本輪pause（1794152132）。
- Virgo使用原scanner在上輪恢復後自行重開的新程序31558/start5775696，不額外重開。
  啟用一次後先有host mapping／舊status，未冒稱ready也未重送；稍後同程序waiting-cards，
  進入頁面後新鮮ready。七階段journal完整。探險「黃色金幣苗」、花苗細分金苗名稱與
  長字縮小實際可見；OFF後兩頁原名／截斷還原。
  私人ON PNG尾碼1794152622642351800、1794152666540413400；OFF尾碼
  1794152733772113700、1794152766878326600。23:46解除本輪pause（1794152819）。
- Libra恢復後direct/fallback曾逾時，原scanner依既有政策自行冷啟動；沒有追加worker、
  手動重送或修改scanner。23:47新程序1034/start21268806已無Lens mapping，出現
  非零direct掃描（6 rows／623 bytes）及新上傳。站台data1794152832766／upload1794152832946
  晚於本輪解除時間；不能用先前心跳代替這項證據。
- 23:48 Virgo本機pause已解除、scanner SHA不變、pending空、Lens OFF、所有threads
  無tracer；當時站台僅心跳更新，新業務接受仍待後續確認。兩頁效果與掃描恢復分開記錄。
- 23:52補查：Virgo原scanner自行按既有恢復政策重開為52984/start5934382，沒有Lens
  mapping；一次fallback逾時後出現新的direct/object掃描（3 rows／328 bytes）及上傳。
  站台data1794153122777／upload1794153122956晚於本輪resume1794152819，原job429
  的target亦前進。Libra同刻持續新接受（data1794153122857／upload1794153123038）。
  兩台enabled且未paused；本輪掃描交還確認完成，不代表無中斷或全天穩定。
- 全程未派遣／領取／拔苗／GPS操作，沒有OS重啟。這是兩Android、同156.1的重開再啟用
  回歸，不是第二遊戲版本、所有Android或長時間穩定驗收。

## 2026-11-08 23:12–23:20：同一0.3.1 Virgo兩頁回歸

- Virgo instance3/API35/x86_64/libnb.so/156.1，具owner暫停、pending空與私人備份核SHA／
  owner/mode後，原簽章升級與正常遊戲重開13929→19670/start5721202。使用與Libra完全
  相同的0.3.1 APK；沒有改Root、SELinux、遊戲版本、帳號或安裝額外顯示模組。
- 正常UI確認主畫面與fail-stop後啟用一次。nativebridge完整七階段journal核對同boot／
  PID/start/UID；初始waiting-cards沒有冒稱成功。進入兩頁後新鮮ready，探險「黃色金幣苗」、
  金苗細分名稱與長字縮小實際可見。正常UI OFF後兩頁原名／原截斷均還原。
- 全threads無tracer、同PID正常返回主畫面，23:20只解除本輪pause（1794151231），
  scanner SHA不變且pending空。剛解除時只有心跳較新，沒有將舊上傳算作恢復，業務復查見後補。
- 私人PNG、backup及attempt保留；未派遣／領取／拔苗／購買。0.3.1目前完成兩個Android
  環境、同一156.1版本的兩頁ON/OFF，**第二遊戲版本尚未驗收**；OS重啟亦未驗。

23:27補查：Virgo原scanner在解除後首次direct/fallback逾時，自行依既有policy冷啟動遊戲，
新PID31558原生掃描ready，後續已有三筆`mode=direct source=object`完成與上傳。
站台新資料1794151625653／上傳1794151625829均晚於解除pause時間；Libra亦持續新接受。
此刻兩台enabled且未paused、currentJobId空，故不虛構新job ACK。
沒有另行kill／重啟／啟動第二worker或修改scanner。這是短期掃描恢復，不是全天穩定。
Libra自建JNI研究APK已在核對SHA及程序結束後移除；私人APK／receipt保留，可重新安裝，
不是使用透視鏡所需的額外套件。


## 2026-11-08 22:55–23:11：ARM64 JNI與0.3.1 Libra驗收

- 自有Android研究App使用與正式版相同ARM64 backend／KittyTrace／supervisor（僅編譯期
  固定不同套件與thread白名單），完成真實JavaVM的JNI_OnLoad、GetEnv、worker attach／
  detach、原native thread正常返回及後續JNI呼叫。錯game PID與錯start均在attach前拒絕。
  初次PM路徑owner過嚴亦在attach前拒絕；改用正式版原有root/system owner規則後通過，
  不修改裝置權限／SELinux。研究期間game PID/start、scanner SHA不變、無pause或tracer。
- JNI研究receipt SHA256 `86f08989babc47813c88aa2d89f5fa1badff2cb6309448cd044af7c36677b8f4`；
  journal核對同PID/start/UID及完整七階段，SHA256
  `64986247bf93ff625ff587e3b9636591a3cda6574307ca18c4309fdadf373fc5`。
  研究APK不是終端使用者依賴，也不能單獨代表遊戲效果。
- 產品0.3.1/code12為patch：修正ARM64呼叫、snapshot及有界收容；不新增遊戲profile。
  26 compatibility、29 installed、27 session、8 ZIP及4配對SHA檢查、雙ABI與原簽章建置通過。
  不可變APK SHA256 `e6262ccdbe50314ebe80063c67943e59a3cae4b5cc9dbae9059197849d2eb284`。
- Libra API34/ARM64/Enforcing、156.1：正常具owner暫停、pending排空、原APK/App資料/attempt
  私人備份並核SHA/owner/mode後原簽章升級。遊戲22516→29467/start21011096正常重開。
  正常UI要求主畫面與fail-stop兩項同意；缺第二項時拒絕，重新確認後只啟用一次。
- 同PID/start新鮮ready及實際花苗／未領回探險名稱可見，長金苗名稱縮字。
  正常UI OFF後兩頁還原原名／字型，沒有派遣、領取、拔苗或庫存操作。
  載入journal七階段完整，沒有以RETURNED_UNVERIFIED本身代替畫面驗收。
- 23:11解除僅本輪pause（1794150663），Lens OFF、遊戲主畫面、全threads無tracer、
  scanner SHA未變、pending空；站台新資料1794150676589／上傳1794150676754晚於恢復時間，
  enabled且未paused，原job429有target。只證明短期恢復，不是全天穩定。
- 此時Virgo仍0.3.0，0.3.1同版回歸另行記錄；第二遊戲156.0、其他ROM及OS重啟未驗。
  未commit/push或公開發布。下列0.3.0及「未安裝」敘述為對應時間的歷史紀錄。

## 2026-11-08 22:42後：ARM64整合開發候選（未安裝）

- `arm64_backend`及實際KittyTrace overlay接入工作區；持久CALLING ACK、完整CPU狀態、
  有界syscall／函式、UNKNOWN停止worker與pidfd收容，不再依原upstream無界呼叫。
- Libra自有程序32例通過，其中真正KittyInjector完成SO載入、constructor／export呼叫、
  卸載、snapshot相同及原程序繼續。包含修復syscall-exit的x7 kernel覆寫回歸。
  **沒有JNI／ART，也沒有對遊戲載入新候選**；詳見[ARM64證據](ARM64_LOADER_SAFETY.md)。
- 本輪沒有pause／APK安裝／遊戲重開；game PID/start及scanner SHA不變、全部threads
  無tracer、Lens OFF。已安裝產品仍為下列0.3.0，不能追溯附加本輪保護。
- 最終新增載入前後snapshot核對後已重跑完整候選建置：26 compatibility、29 installed、
  27 session、8 ZIP及4配對SHA通過，雙ABI與封裝完成。未簽章候選SHA256
  `a1c17b9012fc13984c8232def85aa78dc9d480697f55fc90cd112a383fb3966b`，明確禁止安裝／交付。
  不代表App／遊戲驗收；交付不得沿用0.3.0產物或版號。第二遊戲156.0仍待隔離環境與登入。
- 22:50前後正式唯讀GET：兩台enabled、未paused、原job429、更新的data/upload接受，
  uploadSilent=false。已交付0.3.0 SHA重新核對一致；未commit/push／簽章／發布候選。

## 2026-11-08 22:23–22:31：ARM64安全研究補驗（不改已安裝APK）

- 新的純自有fork-child ARM64工具在Libra API34／Enforcing通過15類別輪次及90次
  參數拒絕；正常call核對GPR／FPSIMD／TLS pointer／syscall regset／原stack，未知結果
  鎖住context並只回收測試child。100ms期限實測100–101ms，不假設任意副作用可回滾。
- 共用supervisor fixture可在兩ABI建置，Libra及Virgo各7類隔離協定／pidfd測試通過。
  沒有ptrace正式遊戲、未更新／安裝APK、未建立pause；兩台遊戲PID/start及scanner SHA
  不變、全部threads無tracer、Lens OFF。22:31站台有新資料／上傳及原job429進展。
- 該輪只改研究／測試，產品仍0.3.0/code11。當時ARM64入口仍待整合，不能將fixture
  升格為產品驗收；第二遊戲156.0仍只有離線證據。詳見[ARM64研究](ARM64_LOADER_SAFETY.md)。

## 最新狀態：0.3.0/code11候選（2026-11-08 22時段）

| 環境 | 安裝 | 本版實際效果 | 待驗 |
|---|---|---|---|
| Virgo API35/x86_64/libnb.so/156.1 | 0.3.0/code11 | 新遊戲程序正常UI啟用、花苗／未領回探險細分名稱、縮字、兩頁OFF還原；確認單次使用／離開失效 | 156.0、其他ROM、詳細頁、長時間、OS重啟 |
| Libra API34/ARM64/156.1 | 同一0.3.0/code11 APK | 新遊戲程序正常UI啟用、花苗／未領回探險細分名稱、縮字及兩頁OFF還原 | 156.0、其他Android、詳細頁、長時間、OS重啟 |

本批為minor／次版本：新增156.0精確profile，不是對任意遊戲版本開放。
原簽章APK SHA256：`74ff5b6fa214f8c711279fff42046f4a3ed6153a0408d00c495d73be2b15aff8`。
既有APK不覆蓋。兩台遊戲仍為156.1；沒有降版或新帳號測試。

- 完整建置通過：26 compatibility、29 installed-path/digest、27 GameSession、8 ZIP
  與4配對SHA檢查；雙ABI native／renderer／host／Java/dex／16KB封裝及原簽章。
- Libra與Virgo各執行68項native控制／狀態／profile隔離檢查及命名／字型policy，exit0。
  這些只操作自有fixture，不能替代兩頁畫面。
- 兩個遊戲ELF／metadata來源比對與26個故障變體拒絕通過；9項離線parser測試通過。
  156.0尚未實機驗證；來源與可重跑流程見[精確設定檔](GAME_PROFILES.md)。
- Virgo在具owner暫停、pending空、OFF且全部threads無tracer後，備份原APK／App資料／
  全部attempt，核SHA與root-only權限，再正常遊戲重開20468→41667/start5260856，
  install-r相同原簽章0.3.0。舊status不計入新程序證據。
- Virgo實測未確認時按啟用拒絕；勾選後先離開App再返回，勾選清除；重新確認後正常
  啟用，不重送。新鮮同PID/start ready；探險黃色金幣苗、花苗細分名稱及長字縮小實際可見。
  正常UI OFF後兩頁原名及原截斷還原，全部threads TracerPid0，回到地圖。
- Virgo只解除本輪pause（epoch1794146940），scanner SHA未變、pending空；22:10正式GET
  新資料1794147006788／上傳1794147006954晚於解除時間，原job429 target繼續前進。
  不是以heartbeat或controller paused=false替代本機pause／業務恢復證據。
- Libra同樣在具owner pause、pending空、OFF與無tracer後備份／核SHA／owner/mode，
  正常遊戲重開31942→22516/start20702111，原簽章install-r升級。正常UI重新確認／
  啟用後，新鮮同PID/start ready；探險黃色金幣苗、花苗細分名稱及長字縮小實際可見。
  正常UI OFF後兩頁原文／截斷還原，全部threads TracerPid0，回地圖。
  只解除本輪pause（1794147395）；scanner SHA未變，pending空。

22:17正式唯讀GET補查：Libra新資料1794147449087／上傳1794147443377均晚於恢復時間；
Virgo亦持續有較新的資料／上傳接受。兩台enabled、未paused且uploadSilent=false。
此刻兩台currentJobId皆空，不虛構新的job target ACK；僅證明短期恢復收集與上傳。

以上僅顯示測試，沒有派遣、領取、拔苗、購買、GPS或庫存寫入。原始PNG／備份與attempt
保存在私人忽略目錄／root-only裝置目錄，不進Git。未commit/push或公開發布；156.0需先
獲准隔離測試instance並由使用者登入，不能直接降版兩台正式掃描機。目標尚未完成。

## 0.2.2歷史基準（2026-11-08 21時段）

| 環境 | 安裝 | 實際效果 | 待驗 |
|---|---|---|---|
| Virgo API35/x86_64/libnb.so/156.1 | 0.2.2/code10 | 正常UI啟用、兩頁名稱／縮字及OFF還原；新遊戲程序再次啟用／還原 | 詳細頁、長時間、OS重啟與其他遊戲版 |
| Libra API34/ARM64/156.1 | 0.2.2/code10 | 正常UI啟用、兩頁細分名稱／縮字與OFF還原；正常遊戲重開後再啟用、捲動重用及還原 | 詳細頁、長時間、OS重啟與其他遊戲版 |

### 0.2.0→0.2.2 NativeBridge正式入口測試

0.2.0/code8為minor：新增獨立NativeBridge候選入口及native控制交易；0.2.1/code9、
0.2.2/code10為實測修錯patch。已交付每版位元組保留，不覆蓋舊產物。

- 22 compatibility、29 installed path/digest、8 ZIP及4配對SHA JVM測試通過；雙ABI
  native、ARM renderer、x64 host、Java/dex／原簽章建置通過。原生權限policy新增8正反例，
  Libra及Virgo執行通過。七類監督程序fixture通過，只使用／停止自有子程序，沒有執行ptrace，
  不代表在正式遊戲刻意製造未知呼叫亦已驗收。
- Virgo明確暫停掃描，確認pending空、保留scanner SHA；原0.1.6 APK／App資料私有備份，
  SHA及owner/mode核驗後升級。沒有清資料、換簽章、加顯示模組或修改SELinux。
- 0.2.0實際在ATTACHING後拒絕：切到Lens使game所有候選thread進入do_freezer_trap，
  尚未遠端呼叫。保留UNKNOWN，未對同程序重送。0.2.1改為明確按鈕先切回遊戲。
- 0.2.1在新程序正常載入host並detach，卻沒有renderer狀態。唯讀確認files為同App UID/GID
  的0771；原receipt目錄policy過嚴。0.2.2允許同App group-write，外部可寫仍拒絕。
  兩次有新原因／修正後才各正常重開遊戲，全部舊attempt保留；沒有無限重啟。
- 0.2.2在game PID9927/start4905599取得完整RETURNED_UNVERIFIED journal；host receipt
  逐步通過精確game／APK驗證、ARM64 load及translated JNI入口。獨立renderer新鮮ready
  與實際畫面才作為效果證據，非單憑上述receipt。
- 花苗頁實際可見「紅色照片鈕扣徽章金苗」、「白色咖啡杯金苗」等及長字縮小；
  探險未領回「黃色花苗」實際顯示「黃色金幣苗」。正常UI關閉後兩頁原文及原截斷還原。
  同PID ready ON診斷bound14/mask255/applied51；OFF後restored36。這些是顯示計數，
  不是遊戲物品操作數；沒有拔苗、派遣、領取、購買、GPS或庫存寫入。
- 全部game threads TracerPid0。私人畫面及原始紀錄位於忽略的`.tools/research/`，不進Git。
  本階段尚未commit/push／公開發布；尚不能宣稱多遊戲版本目標完成。

| 已簽署測試APK | SHA256 |
|---|---|
| 0.2.0/code8 | bf9cb303f85b7bb9c9d08b64ee53c2f231cf561b1f04a9939d17d72c773e9a22 |
| 0.2.1/code9 | 8ce24119564339f78a37e90cab70153e378a2041fcd0e3aec8673d78500d68c5 |
| 0.2.2/code10 | 632130788a8b06447b41f81f1b35fff670e37fcff1ddd7f714cab59a2039ee49 |

21:04–21:05復查：正常UI回地圖、Lens OFF後，僅解除本輪具owner的pause；scanner SHA不變。
正式站GET兩台enabled/未paused，Virgo新的資料與上傳接受均晚於解除pause，scan.pending空。
這證明短期恢復，不代表長時間穩定；此時沒有目前job，不虛構新job target ACK。

### 21:08–21:16 Libra同版回歸

Libra API34/ARM64/SELinux Enforcing、156.1：確認無未決掃描後以本輪owner暫停，
原0.1.6 APK及App資料root-only備份並核SHA，install-r相同0.2.2 APK，不改簽章或清資料。
正常UI啟用後同game PID18143/start19682491，PM renderer映射、新鮮11欄ready，
全部threads TracerPid0。實際未領回探險「黃色金幣苗」及花苗「紅色照片鈕扣徽章金苗」
等細分名稱／長字縮小可見；正常UI OFF後兩頁恢復原名稱與原截斷。沒有領取已完成任務、
拔苗、購買或庫存寫入。私人對照圖與status留在忽略的`.tools/research/`。

回原遊戲地圖、OFF後解除本輪pause（epoch1794143729），scanner SHA不變、pending空、
遊戲PID不變、全部threads無tracer。21:16正式GET的新資料及上傳接受均晚於解除pause；
Libra與Virgo都回到既有job429，target持續前進。這不是全天穩定或第二遊戲版證據。

### 21:21–21:40 同版新程序再啟用與掃描恢復

Libra在本輪具owner的pause、pending空、全部thread無tracer且顯示OFF後，私有備份
attempt原件並核SHA/owner/mode，正常重開遊戲18143→31942/start20410703。正常UI
重新確認主畫面後，同一0.2.2 APK在新程序完成探險／花苗ON、捲動重用及兩頁OFF。
最後applied57/restored57、全部threads TracerPid0；只解除本輪pause（1794144331）。
嘗試查看未領回花苗詳細資訊時遇到容量滿提示，選取消，沒有購買、丟棄、領取或拔苗；
因此詳細頁仍待驗。遊戲重開不等於手機OS重啟。

Virgo重新核對時遊戲已由9927換到20468/start5003555；本輪沒有重啟它，原因未確認。
舊PID的status不計為證據。在新的具owner pause及pending空後，正常UI重新確認並啟用，
同PID新鮮11欄ready；探險「黃色金幣苗」與花苗細分名稱／縮字再次可見。
OFF後兩頁原文／截斷還原，applied51/restored51、全部threads TracerPid0；回原地圖並
只解除本輪pause（1794145110），scanner SHA未變、pending空。

21:40正式唯讀GET確認兩台新資料及上傳接受均晚於各自解除pause時間，enabled且未paused。
Virgo仍在原job429且target前進；Libra此刻無目前job，不虛構新target ACK。這是短期恢復。
本輪發現UI勾選會沿用舊確認，實測均先重新勾選；後續來源已新增單次確認、離開App失效、
勾選時綁定PID/start及載入前再次核對。27項session parser／tuple正反例及完整candidate
建置通過，但尚未交付或驗證此UI修正；不得當作已安裝0.2.2行為。

以下為歷史分層證據，不能把舊「未啟用」描述套用到上述最新候選。

## 匯入前的 0.1.4/code5 原型

- Java/dex/原簽章 APK 與 ARM64/x86_64 loader、ARM64 renderer 建置通過。
- 19 個 compatibility JVM 案例通過：API 邊界、ABI 拒絕與精確遊戲版本/code。
- Virgo 獨立 shell 的 identity 九例及命名／字型 policy 執行通過。
- 原控制中心完整 app/native verify 最終通過，但不涵蓋獨立 App 全部行為。
- Virgo Android15/x86_64/156.1：0.1.3 無公開 namespace 而退出，沒有 renderer 顯示成功。
  0.1.4 停用此 backend。測試後原掃描恢復，五個新 object／非零上傳／完成 ACK 有紀錄。
- Libra Android14/ARM64/156.1 與 Virgo Android15/x86_64/156.1 的後續畫面都是原地圖基準，
  不是本 App 花苗清單或開關驗收。未宣稱 Libra 已安裝本 App。

## 獨立 repo 初次匯入

本次只抽取來源、調整 include/build 路徑、使用 pinned submodule，並將簽章改成
明確 repo 外 keystore＋環境變數；產品執行來源不改，保留0.1.4/code5歷史身分。
不操作手機／模擬器，不發布二進位。

2026-11-08 在新 repo 的獨立建置通過（exit 0）：
- 19 個 compatibility JVM 案例通過。
- ARM64/x86_64 loader 與 native 測試程式編譯通過；本輪沒有執行 native 測試。
- ARM64 renderer、Java/dex、未簽章 APK 打包及 zipalign 通過。
- 未簽章 APK SHA256：`596ef7408e2aac6b19b3f3ec70be10861a82e7fedb42151e963a208dfbf5fa29`。
- 新的外部 keystore 簽章入口尚未實際簽署驗證；未簽章產物不等同既有已簽署 APK。
- 以上僅為建置／JVM 證據，不代表 root 載入、花苗畫面或多版本相容已通過。

### 2026-11-08 15:22 補充：效果截圖前置查核

本輪只讀核對正式節點身分、套件、ABI、遊戲 PID、載入映射及新鮮回報；
沒有暫停掃描、安裝、注入、導航、重啟或修改裝置設定。

| 裝置 | 新鮮環境 | 顯示前置條件 |
|---|---|---|
| Libra | API34／arm64-v8a，遊戲156.1/code1793076318，PID26135 | 獨立 App 未安裝；控制中心0.15.25/code139仍在。目前沒有獨立renderer映射、控制檔或狀態檔。現行App僅依控制中心套件存在就拒絕接管，因此不能直接當作可驗的獨立App環境。 |
| Virgo | API35／x86_64／libnb.so，遊戲156.1/code1793076318，PID54319 | 獨立0.1.4/code5已安裝，preview OFF，無renderer映射及狀態檔；現行Java/native明確拒絕x86_64載入。 |

使用者要求的是兩台的「探險頁」及「花苗頁」套用效果，前次地圖基準圖不滿足要求。
本次兩台均未達套用前置條件，沒有產生或冒稱任何套用成功截圖。
後續需先完成各自載入／共存條件，再擷取實際頁面、核對同PID新鮮套用回報，
並驗證OFF還原；不得把原生未修改頁面或其他裝置舊圖當成獨立APK成果。

APK可以共用UI與遊戲renderer並內含多ABI載入器；需要分離的是ARM64與NativeBridge
載入後端，而不是僅以手機／模擬器名稱拆包。現行雙ABI建置不等於雙平台可用。

## 2026-11-08 15:37–15:52：Libra 移除控制中心與獨立 APK 實際驗證

目標：Libra ARM64／Android14 API34／遊戲156.1/code1793076318。
版本：0.1.5/code6，**patch**，原因為修正 Enforcing 環境的已觀測載入路徑錯誤。

- 先以具期限、可歸屬本次的本機暫停入口暫停掃描並等待 pending 排空。
  私人備份包含控制中心 APK／測試套件／資料及舊核心，核 SHA、owner/mode 後操作。
- 移除 `dev.ody.pikmincontrol`、`dev.ody.pikmincontrol.tests`；原已 disable 且未映射的
  `pikmin_nectar_rpc` 從 modules 移至 root-only 私人備份，不刪除原件。
  保留 scanner、Hunter、Magisk、LSPosed 與其他非控制中心功能；掃描設定及模組 SHA 未改。
- 0.1.4 實際遇到 `dlopen ... Permission denied`：renderer 位於 shell 暫存目錄。
  保存原 attempt／load log 並核 SHA；確認 tracer=0、未載入 renderer、無待處理掃描，
  只重新開啟遊戲一次。未清除未決、未停用 SELinux，也沒有重啟手機。
- 0.1.5 改用 Package Manager 原生程式庫路徑，原簽章升級安裝後，裝置 APK SHA
  與本機產物一致：`12b0a142653c548e98a9ea2cd1d4bd2d0b2dc1bad19b50105469784b789585a3`。
- 19 項 compatibility JVM 測試、雙 ABI loader／ARM64 renderer／APK 建置及簽章驗證通過。
  Libra 原生執行 identity/path policy 與 seed naming/font policy 測試通過；
  新路徑測試含 2 項合法、10 項拒絕案例。
- 新遊戲 PID6420 同 PID 新鮮 `ready`、renderer 映射、TracerPid=0。
  ON 時已觀察 bound17、mask255、applied66；OFF 時 restored43。計數是顯示診斷，非物品變更數。
- **實際花苗頁**：可見「紅色照片鈕扣徽章金苗」、「藍色咖啡杯金苗」等細分名稱；
  長文字自動縮小。**實際探險頁**：未領回的「黃色花苗」顯示為「黃色金幣苗」。
  正常 UI 關閉後，兩頁均還原原名；花苗頁原有截斷也恢復，形成同裝置 ON/OFF 對照。
  未拔苗、派遣、領取、購買或改動庫存。私人 PNG 不進 Git。
- 測試後關閉顯示、回到遊戲地圖，15:52 移除的僅是本輪所擁有的暫停檔。
  scanner／Hunter 雜湊一致；恢復掃描後的業務證據另見下方補記。

15:53–15:54 復查：新 object refresh、`completed point=80 rows=+1`、新增上傳118 bytes，
upload offset由26334173前進至26334291；已安裝 agent 的 completed 訊息只在
`send_scan_ack` 成功後輸出。正式站唯讀 GET 的資料／上傳接受時間均已晚於解除暫停時間，
enabled=true、paused=false；不是只憑心跳判定恢復。最終保留 Lens 安裝、顯示 OFF、
遊戲前景及原掃描。此 patch 尚未 commit/push／發布，不宣稱已同步遠端。

### Virgo 同輪核對

15:51 新鮮確認 Virgo instance3／API35／x86_64／libnb.so／遊戲156.1，
獨立 APK0.1.4/code5、無控制中心；當前遊戲 PID60297、TracerPid=0、preview OFF，
無 renderer 映射及狀態。Java/native 仍明確拒絕此 NativeBridge 後端。
本輪未安裝／注入／重啟／暫停 Virgo；正式站唯讀 GET 顯示 enabled、未 paused 且有新資料接受時間。
**Virgo 未通過，沒有兩個環境都能顯示的結論。** 不重複前次失敗試載或繞過拒絕守門。

## 下一階段

2026-11-08 16:57後續：新增僅trace自有fork子程序的研究工具，Virgo API35十項正常／逾時／
暫存器還原／恢復執行測試通過。唯讀核實現行libnativeloader的ClassLoader namespace等匯出符號。
未載入NativeBridge canary、未解除x86_64 blocker、未改APK或遊戲、未暫停原掃描；
不是模擬器花苗顯示驗收。細節及下一階段見[相容研究](COMPATIBILITY_RESEARCH.md)。

1. NativeBridge 隔離測試、timeout/restore 與 staging owner 交易。
2. 擴充 ARM64 的 Android 版本與 Root provider 實機驗收；Libra API34 一台不能代表全部。
3. 逐版本檢查庫存、探險列表／詳細頁、OFF 還原、捲動重用及遊戲／App 重啟。
4. 每個新遊戲版本新增整組已審查精確 profile；未知版本維持原文。
5. 不以本機測試、建置、安裝或心跳替代實際畫面驗收。

### 2026-11-08 18:29：NativeBridge 隔離階段進展

自有背景測試APK在Virgo API35通過正常ARM64 JNI，並在兩個新程序取得真正的ClassLoader
bridged namespace、載入ARM64 canary、呼叫trampoline取得4項正確結果。第二程序亦通過
缺library／缺symbol拒絕；7項測試包程序名稱policy通過。原遊戲未注入，掃描未暫停。
詳細產物／失敗／限制見[相容研究](COMPATIBILITY_RESEARCH.md)。
這是隔離載入路徑證據，不是正式透視鏡雙平台／多遊戲版本／SELinux Enforcing相容驗收。

18:35補驗：同產物新程序重跑、兩個缺失項目負例與90秒正常FINISH通過；另以自有測試
程序刻意逾時，watchdog只終止該程序並核對回收，遊戲PID不變且無tracer。
站台確認Libra/Virgo有後續新資料／上傳接受。正式產品尚未整合此路徑，goal仍active。

18:37後補驗：Virgo自有測試通過translated JNI_OnLoad的錯key拒絕、重複初始化單worker、
ARM64 worker接入／離開JVM。再以code4把ARM64 canary只放在同一APK asset，直接從APK
ZIP entry載入，全部canary與lifecycle項目通過，Java正常FINISH。簽章後16KB對齊已查核。
有界ZIP讀取／SHA policy在Virgo通過2正例、28負例、2個SHA向量及實際APK正確／錯誤SHA。
詳細產物與失敗留存在[相容研究](COMPATIBILITY_RESEARCH.md)。
**仍非正式遊戲顯示、多Android／多遊戲版驗收；production refusal未解除。**

18:55補驗：SHA gate已接入研究host，新程序完成驗證後載入、JNI生命週期與正常FINISH。
無測試程序／tracer殘留。掃描曾有逾時，停止新增裝置實驗後唯讀確認兩台有新的站台資料／
上傳接受；未修改掃描器，不能把這次進展當成全天穩定驗收。未commit/push或發布。

### 2026-11-08 19時段：載入交易與系統呼叫隔離

- `load_journal.h`已接入loader來源；兩ABI native編譯通過。Libra API34／Enforcing與
  Virgo API35各執行85項檢查，包括六個崩潰點、跨程序鎖、舊v1／UNKNOWN不覆寫、不重送、
  symlink/hardlink/FIFO及權限拒絕。只操作自建fixture；沒有對遊戲載入新版loader。
- 研究overlay修正真正KittyTrace的syscall/stop等待與internal restart結果判定，Virgo執行
  15項fork-child案例通過：正常、逾時、tracee訊號、tracee退出、tracer訊號干擾。
  存活子程序GPR逐byte還原、heartbeat繼續並正常回收；不是FP/stack/TLS/dlopen副作用驗收。
- 新增payload／journal／overlay尚未交付成正式APK。x86_64仍拒絕，UI拒絕原因文字改為
  尚未完成正式載入／復原驗證，不再誤稱ROM沒有任何可用namespace。
  產物、失敗與限制見[相容研究](COMPATIBILITY_RESEARCH.md)。

### 2026-11-08 19:27：x86_64呼叫狀態與實際隔離APK載入

- 新增研究用獨立stack／GPR／完整NT_X86_XSTATE保存及read-back檢查；逾時、未知訊號、
  fault或退出均為UNKNOWN，禁止同context重試，不假設TLS／heap／dlopen鎖可回滾。
  Virgo五類各三輪共15項通過；正常call另做連續第二次返回與原child heartbeat恢復。
  舊syscall15項也重新通過。這不是production loader驗收。
- 研究APK升至0.0.5/code5，同簽章、不清資料；提供30秒限定的專用user-space thread。
  實際研究loader改在同TGID、名稱／start核對的thread工作，成功以guarded scratch stack
  載入host，CPU狀態逐byte還原；原生host完成真ClassLoader namespace、APK內ARM64
  canary四值、缺失lib／symbol拒絕、JNI bad-key／單worker生命週期檢查。
  PID28908最後CALL_THREAD_FINISHED、FINISH PASS，程序結束，無probe/tracer殘留。
- 曾因Android argv零填充被嚴格identity拒絕，修正為只允許末端NUL；另一次主執行緒
  system-call context被拒絕，**沒有解除守門**，改用自有測試thread。失敗原件仍保存。
- 未對遊戲注入、重啟或建立pause；新snapshot遊戲PID25272/TracerPid0。兩台站台接受時間
  有前進，但非全天穩定驗收。正式遊戲沒有這個自建thread，安全thread選取、PM封裝、
  正式兩頁顯示/OFF/重啟及第二遊戲版本仍待完成；產品x86拒絕未解除。

### 2026-11-08 19:37–19:40：0.1.6單APK雙ABI PM-loader驗證

目標：Libra API34/ARM64/Enforcing與Virgo API35/x86_64/Permissive。
版本0.1.6/code7，patch，修正取得native鎖之前覆寫loader執行檔的競態；不新增遊戲支援，
不聲稱NativeBridge正式可用。原0.1.5及更早APK不覆蓋。

- 19項compatibility＋27項installed path/digest JVM檢查通過；雙ABI loader／native tests／
  ARM renderer／Java/dex／APK建置及原簽章驗證通過。APK內兩個loader均stored、SHA與
  內嵌digest相符，無legacy `assets/seed-root-*`；最終APK 16KB ZIP對齊檢查通過。
- 新鮮核對兩台原遊戲156.1、Lens OFF、無tracer、無scan pause。root-only備份原APK及
  App data，核APK SHA及備份owner/mode後install-r，不清資料、不指定ABI、不重開遊戲。
- 同一signed APK SHA256 `d13a20ca9ac450acf5f98978f167a88f544be9afafc154df94735740638de350`。
  PM在Libra自動選arm64-v8a、Virgo選x86_64，均回讀code7／0.1.6及相同APK SHA。
- 兩台實際執行PM安裝位置的`libseed_loader.so --self-check`成功；檔案owner1000:1000、
  mode755。同位元組複製到`/data/local/tmp`後必定stage23拒絕，沒有修改SELinux。
  兩ABI更新的identity／installed path原生policy各在對應裝置執行通過。
- 安裝前後Libra遊戲PID18143、Virgo25272不變，TracerPid0；控制檔仍OFF。未啟用顯示，
  未暫停／修改scanner，站台兩台有後續新接受資料／上傳。原備份及所有attempt保留。
- **這是安裝、ABI／root exec／policy驗收，不是0.1.6花苗或探險效果驗收。**
  UI整個ON/OFF交易仍需native owner整合；ARM正式call仍用原upstream、x86載入仍拒絕。
  未commit/push或公開發布；不把這兩個Android版本的自檢升格成多版本顯示相容。

### 2026-11-08 19:50–20:00：共用bridge adapter／正式候選來源／跨APK隔離

- `bridge_platform.h`由canary與正式候選host共用。Virgo實際隔離程序40256通過錯誤套件、
  versionName、versionCode拒絕及正確0.0.5/code5接受；原APK SHA／namespace／4值JNI／
  bad-key／單ARM worker生命週期項目均通過，最後FINISH PASS並結束。
- 新正式候選`seed_bridge`以156.1精確guard及既有ARM renderer SHA編譯通過；
  **未載入遊戲、未包入已安裝APK**。兩ABI新增package/path policy在Libra及Virgo執行通過。
- 發現0.1.6 ARM asset壓縮；新Java封裝檢查8項fixture通過，對現有0.1.6確實拒絕。
  使用相同既有payload做未壓縮／16KB隔離重封裝，必要native entry與SHA檢查通過。
  該未簽名檔明確標示NOT-FOR-INSTALL，未交付／安裝；現有0.1.6不修改、不冒換版本。
- 第二次隔離程序44342經真ClassLoader namespace直接載入**另一App已安裝APK**中的
  ARM renderer，能取得translated JNI_OnLoad；只傳錯誤key驗證拒絕，沒有啟動renderer或hooks。
  接著原canary全鏈仍通過。這比自身APK fixture更接近正式布局，但不是遊戲顯示驗收。
- 遊戲PID25272、TracerPid0，未建立scanner pause；兩台有新的站台接受資料與上傳。
  不宣稱全天穩定。沒有第二遊戲profile，正式ON/OFF／重啟及安全game thread入口仍未完成。
  本階段不交付新產品版本、不commit/push或發布；目標持續進行。

20:01復查：44342亦正常FINISH PASS、probe消失，game25272無tracer、無scanner pause。
19項compatibility／27項installed-path JVM回歸再通過。兩台站台已有新接受資料／上傳，
且正在既有掃描job；後續遊戲UI／注入測試需重新確認批次狀態並正常協調暫停，不打斷在途。

### 2026-11-08 20:03–20:16：候選native控制交易

Java／native／renderer共同改動：native持有同一lease完成OFF→必要載入→新鮮同PID/start
回報→ON；OFF可獨立要求，但不繞過正在操作的lease。Java不再在鎖外改寫控制檔。
新狀態為原v1追加start欄，舊10欄回報不能授權新啟用。未知載入紀錄永不補成成功。

- 兩ABI loader、ARM renderer與control/journal tests編譯通過；Android Java全來源編譯通過。
- Libra API34與Virgo API35，各執行最終53項控制／狀態／載入紀錄檢查通過；涵蓋正常ON/OFF、
  同／跨程序鎖、writer退出後持久性、symlink/hardlink/FIFO/mode拒絕、PID/start／時效／版本／
  欄位不足與UNKNOWN／部分載入紀錄拒絕。只操作自建fixture，無遊戲寫入／注入。
- Virgo原journal85項回歸（含六個crash點）再通過；這不是新控制寫入的每個crash點故障注入。
- 遊戲PID18143/25272與TracerPid0持續；兩台0.1.6不變，未暫停scanner。20:13站台Libra仍
  執行job429，Virgo已無目前job，兩台有新接受資料／上傳。不能用此snapshot取代下輪核對。
- 沒有產生／交付新APK、未commit/push。下一交付需配對候選APK/renderer；若同批完成
  NativeBridge新功能，按minor選下一版本，現階段不能把未交付來源標成0.1.6實機行為。
  後續重點為正式NativeBridge入口及真正遊戲頁面驗收，不以更多fixture代替它。

### 2026-11-08 20:25–20:32：Virgo實際遊戲entry及同批單APK配對

- 新的只讀stop元件在自有fork child通過wrong TGID/start拒絕及12次user-space停止／釋放／
  heartbeat繼續；沒有對child注入或修改register。不是signal/fault全矩陣驗收。
- Virgo instance3/API35/x86_64/libnb.so/156.1：首次限定單一UnityMain名稱的工具因重名拒絕，
  **在ptrace前退出5**；立即解除本輪pause。之後觀察到game PID由25272變成57557，
  本輪沒有發出重開／kill；不猜測重啟原因。新程序有多個繼承UnityMain名稱的thread。
- 修正候選篩選，重新核對身份、建立第二個具期限的自有pause、等agent明確locally paused且
  scan.pending空。對新game PID57557、TID57783做12次只讀取得／釋放：10次user-context、
  2次kernel或不可讀狀態；沒有寫register、遠端call、load、UI操作或game RPC。
  每次detach成功，遊戲PID不變；解除本輪pause，原scanner SHA不變。
- 20:32正式站GET顯示兩台enabled/未paused、有晚於解除pause的新資料與上傳接受。
  這是短期恢復證據，不是全天穩定性或新renderer效果。
- 候選APK完整建置通過：19 compatibility、27 installed-path、8 ZIP layout及4新配對SHA
  正負例；雙ABI loader、ARM renderer、x64 host、Java/dex/封裝均完成。
  host綁本批renderer，不再沿用已安裝0.1.6 pin。首次因Windows CMake receipt CRLF而被
  layout拒絕，改為明確LF後通過；沒有放寬receipt長度。
- 未簽名candidate SHA256 `543af7948558c9d0183286bb8acb297d717432c6e5d594d17264643cecba080f`。
  **不供安裝／交付**，裝置仍0.1.6；產品版本不因研究建置推進，正式x64 gate仍關閉。
  未commit/push。遠端call未知副作用的正式收容／復原、真正遊戲兩頁ON/OFF／重啟、第二
  遊戲profile尚未完成，不能宣稱多版本目標達成。


後續normal TB加scalar host的同API31 ARM軟體guest取得實際API31／ARM64／Enforcing，並進入SystemServer；舊套件27個context分項有預期結果，但真ELF載入仍失敗。獨立產品15s／2s界限研究的supervisor10/10通過，正常ELF load卻仍UNKNOWN／收容，沒有普通App／JNI／遊戲資格。每輪adbd Root後皆實際重核unroot UID2000。詳見[Linux分層證據](API31_LINUX_HOST_RESEARCH.md)。


Scalar完整Android其後由Watchdog殺掉阻塞於PM政策讀取的SystemServer，未完成boot；已在UID2000後正常console關機／inferior exit0。另以host MMU vector-save取代scalar generator選擇，原V2及V3c CPU7/7、故意NULL-fatal與host ABI／拒絕控制已驗；這是明確改動host程序資料的研究，完整Android／App／Root及遊戲另驗，不放寬時間或版本守門。見[最新Linux分層結果](API31_LINUX_HOST_RESEARCH.md)。


Vector-save完整API31 ARM guest另次獨立觀察取得新boot／API31／ARM64及SystemServer entered，25分鐘仍未完成boot，沒有執行Root／native stress或安裝APK。UID2000／Enforcing確認後正常關機、inferior exit0。本輪未取得Watchdog kill證據，不套用前輪原因，API31遊戲仍未通過。另準備原簽章0.5.1/code16長字下限候選，建置／host policy檢查已通過，畫面驗收尚未開始，詳見[本版候選](PRODUCT051_FONT_CANDIDATE.md)。
