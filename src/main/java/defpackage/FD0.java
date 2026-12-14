package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class FD0 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ XI1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ FD0(XI1 xi1, int i) {
        super(1);
        this.P = i;
        this.Q = xi1;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        boolean z = false;
        XI1 xi1 = this.Q;
        switch (this.P) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                if (((ED0) entry.getValue()).c && AbstractC2894ag3.b(((ED0) entry.getValue()).d.a, xi1.a) && ((ED0) entry.getValue()).f.P) {
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                int iIntValue = ((Number) obj).intValue();
                List list = KH1.a;
                return KH1.v("block", iIntValue, xi1.a, new C5911ly1[0]);
        }
    }
}
