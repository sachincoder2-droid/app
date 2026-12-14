package defpackage;

/* JADX INFO: renamed from: vH2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC8410vH2 {
    OWNER("owner"),
    GUARDIAN_OFF("guardian_off"),
    APP_LOCK_GUARDIAN_OFF("app_lock_guardian_off"),
    NO_OWNER_VOICE("no_owner_voice"),
    NO_RECOGNITION("no_recognition"),
    NOT_JUDGED("not_judged"),
    NOT_SURE("not_sure"),
    NOT_OWNER("not_owner"),
    TWINS("twins");

    public final String O;

    EnumC8410vH2(String str) {
        this.O = str;
    }

    public final boolean a() {
        return this == OWNER || this == GUARDIAN_OFF;
    }

    public final boolean b() {
        return this == NO_OWNER_VOICE || this == APP_LOCK_GUARDIAN_OFF;
    }
}
