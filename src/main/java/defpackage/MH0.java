package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class MH0 {
    public static final MH0 O;
    public static final MH0 P;
    public static final /* synthetic */ MH0[] Q;
    public static final /* synthetic */ C5954m70 R;

    static {
        MH0 mh0 = new MH0("HINDI", 0);
        O = mh0;
        MH0 mh1 = new MH0("BANGLA", 1);
        P = mh1;
        MH0[] mh0Arr = {mh0, mh1};
        Q = mh0Arr;
        R = new C5954m70(mh0Arr);
    }

    public static MH0 valueOf(String str) {
        return (MH0) Enum.valueOf(MH0.class, str);
    }

    public static MH0[] values() {
        return (MH0[]) Q.clone();
    }
}
