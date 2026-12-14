package defpackage;

import java.util.List;

/* JADX INFO: renamed from: fI0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4127fI0 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ long R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4127fI0(long j, int i, String str) {
        super(1);
        this.P = i;
        this.Q = str;
        this.R = j;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        long j = this.R;
        String str = this.Q;
        switch (this.P) {
            case 0:
                ZH0 zh0 = (ZH0) obj;
                return Boolean.valueOf(AbstractC2894ag3.b(zh0.a, str) && zh0.d <= j);
            case 1:
                int iIntValue = ((Number) obj).intValue();
                List list = KH1.a;
                return KH1.p("dm.read", iIntValue, new C5911ly1("from", str), new C5911ly1("seq", Long.valueOf(j)));
            default:
                return C7409rZ1.a((C7409rZ1) obj, 0L, 0L, 0L, 0, "deferred: " + str, 0L, 0L, this.R, false, false, 0, 0, 128767);
        }
    }
}
