package defpackage;

import android.content.Context;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: hu1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4825hu1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ C5359ju1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4825hu1(Context context, C5359ju1 c5359ju1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = c5359ju1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4825hu1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C4825hu1 c4825hu1 = new C4825hu1(this.T, this.U, interfaceC4174fU);
        c4825hu1.S = obj;
        return c4825hu1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        int i = 0;
        Gg3.i(obj);
        Context context = this.T;
        C5359ju1 c5359ju1 = this.U;
        try {
            InputStream inputStreamOpen = context.getAssets().open("licences/" + c5359ju1.b);
            try {
                byte[] bArrG = AbstractC9048xf3.g(inputStreamOpen);
                AbstractC8254uh3.a(inputStreamOpen, null);
                nu1 = new String(bArrG, SD.a);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC8254uh3.a(inputStreamOpen, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            nu1 = new NU1(th3);
        }
        if (OU1.a(nu1) != null) {
            return BP0.a;
        }
        List list = AbstractC6431nu1.a;
        List listD0 = AbstractC5868ln2.d0(AbstractC8011tn2.r((String) nu1, "\r\n", "\n", false), new char[]{'\n'}, 0, 6);
        ArrayList arrayList = new ArrayList((listD0.size() / 40) + 1);
        while (i < listD0.size()) {
            int iMin = Math.min(i + 40, listD0.size());
            int iMin2 = Math.min(80 + i, listD0.size());
            while (iMin < iMin2 && (!AbstractC8011tn2.o((CharSequence) listD0.get(iMin - 1)))) {
                iMin++;
            }
            arrayList.add(AbstractC6552oM.Q(listD0.subList(i, iMin), "\n", null, null, null, 62));
            i = iMin;
        }
        return new DP0(arrayList);
    }
}
