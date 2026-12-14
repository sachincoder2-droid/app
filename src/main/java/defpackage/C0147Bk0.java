package defpackage;

import java.util.regex.Pattern;

/* JADX INFO: renamed from: Bk0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0147Bk0 implements InterfaceC4518gk2 {
    public static final C0432Ed1 c;
    public final String a;
    public final String b;

    static {
        Pattern pattern = C0432Ed1.d;
        c = AbstractC2983b13.b("application/json; charset=utf-8");
    }

    public C0147Bk0(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    @Override // defpackage.InterfaceC4518gk2
    public final Object a(String str, InterfaceC4174fU interfaceC4174fU) {
        return AbstractC5030if3.h(AbstractC5651l00.b, new C0043Ak0(this, str, null), interfaceC4174fU);
    }
}
