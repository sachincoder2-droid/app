package defpackage;

import java.util.Collections;
import java.util.List;
import java.util.Set;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'a0' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: en, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC3991en {
    public static final EnumC3991en A0;
    public static final EnumC3991en B0;
    public static final EnumC3991en C0;
    public static final EnumC3991en D0;
    public static final EnumC3991en E0;
    public static final EnumC3991en F0;
    public static final EnumC3991en G0;
    public static final EnumC3991en H0;
    public static final EnumC3991en I0;
    public static final /* synthetic */ EnumC3991en[] J0;
    public static final /* synthetic */ C5954m70 K0;
    public static final C7191qj1 S;
    public static final List T;
    public static final List U;
    public static final List V;
    public static final List W;
    public static final List X;
    public static final List Y;
    public static final Set Z;
    public static final EnumC3991en a0;
    public static final EnumC3991en b0;
    public static final EnumC3991en c0;
    public static final EnumC3991en d0;
    public static final EnumC3991en e0;
    public static final EnumC3991en f0;
    public static final EnumC3991en g0;
    public static final EnumC3991en h0;
    public static final EnumC3991en i0;
    public static final EnumC3991en j0;
    public static final EnumC3991en k0;
    public static final EnumC3991en l0;
    public static final EnumC3991en m0;
    public static final EnumC3991en n0;
    public static final EnumC3991en o0;
    public static final EnumC3991en p0;
    public static final EnumC3991en q0;
    public static final EnumC3991en r0;
    public static final EnumC3991en s0;
    public static final EnumC3991en t0;
    public static final EnumC3991en u0;
    public static final EnumC3991en v0;
    public static final EnumC3991en w0;
    public static final EnumC3991en x0;
    public static final EnumC3991en y0;
    public static final EnumC3991en z0;
    public final String O;
    public final boolean P;
    public final String Q;
    public final long R;

    static {
        String str = "IDLE";
        String str2 = "idle";
        EnumC3991en enumC3991en = new EnumC3991en(str, str2, null, 0, true);
        a0 = enumC3991en;
        boolean z = true;
        EnumC3991en enumC3991en2 = new EnumC3991en("SLEEP", "sleep", "idle", 1, z);
        b0 = enumC3991en2;
        boolean z2 = true;
        EnumC3991en enumC3991en3 = new EnumC3991en("POUT", "pout", "idle", 2, z2);
        c0 = enumC3991en3;
        EnumC3991en enumC3991en4 = new EnumC3991en("LISTENING", "listening", "idle", 3, z);
        d0 = enumC3991en4;
        EnumC3991en enumC3991en5 = new EnumC3991en("THINKING", "thinking", "listening", 4, z2);
        e0 = enumC3991en5;
        EnumC3991en enumC3991en6 = new EnumC3991en("TALKING_CALM", "talking_calm", "idle", 5, z);
        EnumC3991en enumC3991en7 = new EnumC3991en("TALKING_EXCITED", "talking_excited", "talking_calm", 6, z2);
        f0 = enumC3991en7;
        String str3 = "TALKING_SOFT";
        String str4 = "talking_soft";
        EnumC3991en enumC3991en8 = new EnumC3991en(str3, str4, "talking_calm", 7, true);
        g0 = enumC3991en8;
        String str5 = "TALKING_SULKY";
        String str6 = "talking_sulky";
        EnumC3991en enumC3991en9 = new EnumC3991en(str5, str6, "talking_soft", 8, true);
        h0 = enumC3991en9;
        String str7 = "TALKING_ANNOYED";
        String str8 = "talking_annoyed";
        EnumC3991en enumC3991en10 = new EnumC3991en(str7, str8, "talking_calm", 9, true);
        i0 = enumC3991en10;
        EnumC3991en enumC3991en11 = new EnumC3991en(10, 3458L, "GREET_WAVE", "greet_wave", "idle", false);
        j0 = enumC3991en11;
        EnumC3991en enumC3991en12 = new EnumC3991en(11, 2875L, "LAUGH", "laugh", "idle", false);
        k0 = enumC3991en12;
        String str9 = "IDLE_BREAK";
        String str10 = "idle_break";
        EnumC3991en enumC3991en13 = new EnumC3991en(str9, str10, "idle", 12, false);
        EnumC3991en enumC3991en14 = new EnumC3991en(13, 2083L, "SHY", "shy", "idle_break", false);
        l0 = enumC3991en14;
        EnumC3991en enumC3991en15 = new EnumC3991en(14, 3417L, "WINK", "wink", "idle_break", false);
        m0 = enumC3991en15;
        EnumC3991en enumC3991en16 = new EnumC3991en(15, 2458L, "SURPRISED", "surprised", "idle_break", false);
        n0 = enumC3991en16;
        EnumC3991en enumC3991en17 = new EnumC3991en(16, 2750L, "BLOW_KISS", "blow_kiss", "laugh", false);
        o0 = enumC3991en17;
        EnumC3991en enumC3991en18 = new EnumC3991en(17, 1875L, "HEART_HANDS", "heart_hands", "blow_kiss", false);
        p0 = enumC3991en18;
        EnumC3991en enumC3991en19 = new EnumC3991en(18, 2625L, "NOD_YES", "nod_yes", "listening", false);
        q0 = enumC3991en19;
        EnumC3991en enumC3991en20 = new EnumC3991en(19, 2625L, "SHAKE_NO", "shake_no", "listening", false);
        r0 = enumC3991en20;
        EnumC3991en enumC3991en21 = new EnumC3991en(20, 3208L, "YAWN", "yawn", "sleep", false);
        s0 = enumC3991en21;
        EnumC3991en enumC3991en22 = new EnumC3991en(21, 2292L, "NAMASTE", "namaste", "greet_wave", false);
        t0 = enumC3991en22;
        EnumC3991en enumC3991en23 = new EnumC3991en(22, 2792L, "HEAD_TILT", "head_tilt", "idle_break", false);
        EnumC3991en enumC3991en24 = new EnumC3991en(23, 2500L, "BLUSH", "blush", "shy", false);
        u0 = enumC3991en24;
        EnumC3991en enumC3991en25 = new EnumC3991en(24, 2708L, "GIGGLE", "giggle", "laugh", false);
        v0 = enumC3991en25;
        EnumC3991en enumC3991en26 = new EnumC3991en(25, 1583L, "CHEEKS", "cheeks", "shy", false);
        w0 = enumC3991en26;
        EnumC3991en enumC3991en27 = new EnumC3991en(26, 2500L, "FINGER_HEART", "finger_heart", "heart_hands", false);
        x0 = enumC3991en27;
        EnumC3991en enumC3991en28 = new EnumC3991en(27, 1083L, "CLAP", "clap", "laugh", false);
        y0 = enumC3991en28;
        EnumC3991en enumC3991en29 = new EnumC3991en(28, 3667L, "EXCITED_BOUNCE", "excited_bounce", "laugh", false);
        z0 = enumC3991en29;
        EnumC3991en enumC3991en30 = new EnumC3991en(29, 2417L, "PEACE_SIGN", "peace_sign", "greet_wave", false);
        A0 = enumC3991en30;
        EnumC3991en enumC3991en31 = new EnumC3991en(30, 2542L, "THUMBS_UP", "thumbs_up", "nod_yes", false);
        B0 = enumC3991en31;
        EnumC3991en enumC3991en32 = new EnumC3991en(31, 2292L, "POINT_AT_YOU", "point_at_you", "greet_wave", false);
        EnumC3991en enumC3991en33 = new EnumC3991en(32, 2917L, "PLEADING", "pleading", "shy", false);
        C0 = enumC3991en33;
        boolean z3 = false;
        EnumC3991en enumC3991en34 = new EnumC3991en("HIGH_FIVE", "high_five", "thumbs_up", 33, z3);
        D0 = enumC3991en34;
        boolean z4 = false;
        EnumC3991en enumC3991en35 = new EnumC3991en("HUG", "hug", "heart_hands", 34, z4);
        E0 = enumC3991en35;
        EnumC3991en enumC3991en36 = new EnumC3991en("SHRUG", "shrug", "head_tilt", 35, z3);
        F0 = enumC3991en36;
        EnumC3991en enumC3991en37 = new EnumC3991en("FACEPALM", "facepalm", "shake_no", 36, z4);
        G0 = enumC3991en37;
        EnumC3991en enumC3991en38 = new EnumC3991en("EAR_HOLD", "ear_hold", "pleading", 37, z3);
        H0 = enumC3991en38;
        EnumC3991en enumC3991en39 = new EnumC3991en("DANCE", "dance", "excited_bounce", 38, z4);
        I0 = enumC3991en39;
        EnumC3991en[] enumC3991enArr = {enumC3991en, enumC3991en2, enumC3991en3, enumC3991en4, enumC3991en5, enumC3991en6, enumC3991en7, enumC3991en8, enumC3991en9, enumC3991en10, enumC3991en11, enumC3991en12, enumC3991en13, enumC3991en14, enumC3991en15, enumC3991en16, enumC3991en17, enumC3991en18, enumC3991en19, enumC3991en20, enumC3991en21, enumC3991en22, enumC3991en23, enumC3991en24, enumC3991en25, enumC3991en26, enumC3991en27, enumC3991en28, enumC3991en29, enumC3991en30, enumC3991en31, enumC3991en32, enumC3991en33, enumC3991en34, enumC3991en35, enumC3991en36, enumC3991en37, enumC3991en38, enumC3991en39};
        J0 = enumC3991enArr;
        K0 = new C5954m70(enumC3991enArr);
        S = new C7191qj1(20);
        T = AbstractC6820pM.i(enumC3991en13, enumC3991en14, enumC3991en15, enumC3991en16, enumC3991en23, enumC3991en24, enumC3991en25, enumC3991en26);
        U = AbstractC6820pM.i(enumC3991en11, enumC3991en22);
        V = AbstractC6820pM.i(enumC3991en17, enumC3991en18, enumC3991en27);
        W = AbstractC6820pM.i(enumC3991en12, enumC3991en25, enumC3991en28, enumC3991en29);
        X = AbstractC6820pM.i(enumC3991en30, enumC3991en15, enumC3991en31, enumC3991en32, enumC3991en25, enumC3991en18, enumC3991en26, enumC3991en33, enumC3991en19, enumC3991en20);
        Y = Collections.singletonList(enumC3991en21);
        Z = B52.i(enumC3991en12, enumC3991en25, enumC3991en24, enumC3991en14, enumC3991en16, enumC3991en19, enumC3991en20, enumC3991en15, enumC3991en17, enumC3991en34, enumC3991en38, enumC3991en36, enumC3991en37);
    }

    public EnumC3991en(int i, long j, String str, String str2, String str3, boolean z) {
        super(str, i);
        this.O = str2;
        this.P = z;
        this.Q = str3;
        this.R = j;
    }

    public static EnumC3991en valueOf(String str) {
        return (EnumC3991en) Enum.valueOf(EnumC3991en.class, str);
    }

    public static EnumC3991en[] values() {
        return (EnumC3991en[]) J0.clone();
    }

    public /* synthetic */ EnumC3991en(String str, String str2, String str3, int i, boolean z) {
        this(i, 2500L, str, str2, str3, z);
    }
}
