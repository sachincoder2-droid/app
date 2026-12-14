package defpackage;

import java.io.File;

/* JADX INFO: renamed from: rI2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7342rI2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C8682wI2 S;
    public final /* synthetic */ File T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7342rI2(C8682wI2 c8682wI2, File file, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c8682wI2;
        this.T = file;
        this.U = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C7342rI2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C7342rI2(this.S, this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C8682wI2 c8682wI2 = this.S;
        File file = this.T;
        String strK = c8682wI2.k(file, true);
        if (strK == null) {
            return "unreadable";
        }
        String str = this.U;
        if (str != null && !strK.equalsIgnoreCase(str)) {
            return "hash";
        }
        int iC = AbstractC0094Ax.C(c8682wI2.l(file));
        if (iC == 0) {
            return "";
        }
        if (iC == 1) {
            return "signer";
        }
        if (iC == 2) {
            return "signer-unread";
        }
        throw new C6288nN();
    }
}
