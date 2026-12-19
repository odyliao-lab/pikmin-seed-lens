package dev.ody.seedpreview;

/** Admission is not certification. Exact game profile, independent platform backend. */
public final class Compatibility {
    // Qualified x64 default supports API32/libnb and API35/libnb. The unsigned candidate
    // build generates a private copy from the same switch as the native backend.
    static final boolean API31_CANDIDATE=false;
    static final boolean API34_CANDIDATE=false;
    private Compatibility() {}
    static boolean exactProfile(String version,long code){
        return ("156.1".equals(version)&&code==1793076318L)||("156.0".equals(version)&&code==1792142832L)
            ||extendedProfile(version,code);
    }
    private static long extendedVersionCode(String version){
        if("157.0".equals(version))return 1793360009L;
        if("158.0".equals(version))return 1794902053L;
        if("158.1".equals(version))return 1795053102L;
        if("159.0".equals(version))return 1795997729L;
        if("159.1".equals(version))return 1796101194L;
        if("159.5".equals(version))return 1796726485L;
        return 0;
    }
    // The native report names the byte-identical renderer profile. Admission
    // still requires a separately reviewed package name/version-code pair.
    static String rendererVersion(String version,long code){
        if(!exactProfile(version,code))return null;
        return "158.1".equals(version)?"158.0":version;
    }
    static boolean extendedProfile(String version,long code){
        long expected=extendedVersionCode(version);
        return expected!=0&&expected==code;
    }
    static boolean usesApi32StartupWait(int api,String abi,String version,long code){
        return api==32&&"x86_64".equals(abi)&&("158.1".equals(version)||"159.0".equals(version)||"159.1".equals(version)||"159.5".equals(version))&&extendedProfile(version,code);
    }
    static boolean extendedProfile(String version,String code){
        long expected=extendedVersionCode(version);
        return expected!=0&&Long.toString(expected).equals(code);
    }
    public static String blockReason(int api,String abi,String version,long code) {
        if(!exactProfile(version,code))
            return "遊戲沒有精確配對的設定檔，保留原顯示；不會嘗試舊位址。";
        if(api<28||api>35)return "Android 版本尚未納入原型範圍，保留原顯示。";
        if("x86_64".equals(abi))return api==35||api==32||(API31_CANDIDATE&&api==31)||(API34_CANDIDATE&&api==34)?null:"此 Android 的 NativeBridge 尚未納入候選範圍，保留原顯示。";
        if(!"arm64-v8a".equals(abi))return "此 ABI 尚未支援，保留原顯示。";
        return null; // Candidate ARM64 backend, NOT a device acceptance claim.
    }
}
