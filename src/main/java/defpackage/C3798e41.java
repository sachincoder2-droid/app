package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: renamed from: e41, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3798e41 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ String S;
    public final /* synthetic */ MayaForegroundService T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3798e41(InterfaceC4174fU interfaceC4174fU, MayaForegroundService mayaForegroundService, String str) {
        super(2, interfaceC4174fU);
        this.S = str;
        this.T = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3798e41) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3798e41(interfaceC4174fU, this.T, this.S);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001a  */
    /* JADX WARN: Code duplicated, block: B:9:0x0014  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        String strI = this.S;
        String strJ = null;
        if (strI == null) {
            strI = this.T.X3;
            if (strI == null) {
                strI = AbstractC6652oi3.i(this.T.getApplicationContext());
            }
        } else {
            if (!(!AbstractC8011tn2.o(strI))) {
                strI = null;
            }
            if (strI == null) {
                strI = this.T.X3;
                if (strI == null) {
                    strI = AbstractC6652oi3.i(this.T.getApplicationContext());
                }
            }
        }
        if (strI != null && !AbstractC8011tn2.o(strI)) {
            strJ = AbstractC6652oi3.j(this.T.getApplicationContext(), strI);
        }
        return new C5911ly1(strI, strJ);
    }
}
