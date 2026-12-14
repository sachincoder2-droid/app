package defpackage;

import java.io.File;

/* JADX INFO: renamed from: ae1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2882ae1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C3685de1 T;
    public final /* synthetic */ String U;
    public final /* synthetic */ InterfaceC0659Gi0 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2882ae1(C3685de1 c3685de1, String str, InterfaceC0659Gi0 interfaceC0659Gi0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c3685de1;
        this.U = str;
        this.V = interfaceC0659Gi0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2882ae1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2882ae1(this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C5911ly1 c5911ly1 = C3685de1.e;
            if (c5911ly1 == null) {
                return null;
            }
            String str = (String) c5911ly1.O;
            String str2 = (String) c5911ly1.P;
            File file = new File(this.T.a.getCacheDir(), "memory_last_attach.bin");
            if (!file.isFile()) {
                return null;
            }
            C3685de1 c3685de1 = this.T;
            byte[] bArrK = AbstractC3946ed0.k(file);
            String str3 = this.U;
            InterfaceC0659Gi0 interfaceC0659Gi0 = this.V;
            this.S = 1;
            obj = c3685de1.a(str, str2, bArrK, str3, interfaceC0659Gi0, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return obj;
    }
}
