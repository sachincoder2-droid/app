package defpackage;

/* JADX INFO: loaded from: classes.dex */
public enum IA1 {
    Q("running", true),
    R("stopping", true),
    S("done", false),
    T("failed", false),
    U("stopped", false),
    V("gone", false),
    W("dismissed", false);

    public final String O;
    public final boolean P;

    IA1(String str, boolean z) {
        this.O = str;
        this.P = z;
    }
}
