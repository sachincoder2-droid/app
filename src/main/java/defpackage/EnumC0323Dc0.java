package defpackage;

/* JADX INFO: renamed from: Dc0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC0323Dc0 {
    Q("not_linked", false),
    R("auth", false),
    S("network", true),
    T("not_deployed", false),
    U("no_limits", true),
    V("too_big", false),
    W("account_full", true),
    X("server_full", true),
    Y("refused", true),
    Z("hash_mismatch", false),
    a0("gone", false),
    b0("bad_offer", false),
    c0("source_unreadable", false),
    d0("empty_file", false),
    e0("no_space", true),
    f0("save_failed", true),
    g0("cancelled", true),
    h0("relay_offline", true),
    i0("pc_refused", true),
    j0("interrupted", true),
    k0("taken_elsewhere", false);

    public final String O;
    public final boolean P;

    EnumC0323Dc0(String str, boolean z) {
        this.O = str;
        this.P = z;
    }
}
