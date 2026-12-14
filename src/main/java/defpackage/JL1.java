package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class JL1 {
    public static final JL1 O;
    public static final JL1 P;
    public static final JL1 Q;
    public static final JL1 R;
    public static final JL1 S;
    public static final JL1 T;
    public static final JL1 U;
    public static final JL1 V;
    public static final JL1 W;
    public static final JL1 X;
    public static final /* synthetic */ JL1[] Y;

    static {
        JL1 jl1 = new JL1("HEADER", 0);
        O = jl1;
        JL1 jl2 = new JL1("SUMMARY", 1);
        P = jl2;
        JL1 jl3 = new JL1("EXPERIENCE", 2);
        Q = jl3;
        JL1 jl4 = new JL1("EDUCATION", 3);
        R = jl4;
        JL1 jl5 = new JL1("SKILLS", 4);
        S = jl5;
        JL1 jl6 = new JL1("LANGUAGES", 5);
        T = jl6;
        JL1 jl7 = new JL1("PROJECTS", 6);
        U = jl7;
        JL1 jl8 = new JL1("CERTIFICATIONS", 7);
        V = jl8;
        JL1 jl9 = new JL1("PERSONAL", 8);
        W = jl9;
        JL1 jl10 = new JL1("OTHER", 9);
        X = jl10;
        Y = new JL1[]{jl1, jl2, jl3, jl4, jl5, jl6, jl7, jl8, jl9, jl10};
    }

    public static JL1 valueOf(String str) {
        return (JL1) Enum.valueOf(JL1.class, str);
    }

    public static JL1[] values() {
        return (JL1[]) Y.clone();
    }
}
