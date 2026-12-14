package defpackage;

/* JADX INFO: renamed from: fq2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC4274fq2 {
    /* JADX INFO: Fake field, exist only in values array */
    SHORT("short", "Short", 0.85f, 0.55f, "A nudge. Only if a longer swipe is opening something else."),
    /* JADX INFO: Fake field, exist only in values array */
    NORMAL("normal", "Normal", 0.88f, 0.42f, "About half the screen — what stock Android asks for."),
    LONG("long", "Long", 0.9f, 0.25f, "Recommended. Long enough for the ROMs that want a deliberate drag."),
    /* JADX INFO: Fake field, exist only in values array */
    FULL("full", "Full screen", 0.92f, 0.1f, "Bottom to top. For phones that ignore everything shorter.");

    public final String O;
    public final String P;
    public final float Q;
    public final float R;
    public final String S;

    EnumC4274fq2(String str, String str2, float f, float f2, String str3) {
        this.O = str;
        this.P = str2;
        this.Q = f;
        this.R = f2;
        this.S = str3;
    }
}
