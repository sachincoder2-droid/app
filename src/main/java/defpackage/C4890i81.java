package defpackage;

import android.content.Context;
import java.util.List;

/* JADX INFO: renamed from: i81, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4890i81 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4890i81(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C4890i81 c4890i81 = (C4890i81) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c4890i81.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4890i81(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        int[] iArr = C4103fC0.a;
        Context context = this.S;
        if (AbstractC2894ag3.b(context.getPackageName(), "com.getmaya.android")) {
            List<byte[]> listE = C4103fC0.e(context);
            if (!listE.isEmpty()) {
                if (listE.isEmpty()) {
                    C4103fC0.c = true;
                } else {
                    for (byte[] bArr : listE) {
                        int[] iArr2 = C4103fC0.a;
                        if (C4103fC0.f(C4103fC0.c(bArr)).equalsIgnoreCase((String) C4103fC0.b.getValue())) {
                        }
                    }
                    C4103fC0.c = true;
                }
            }
        } else {
            C4103fC0.c = true;
        }
        int[] iArr3 = C4103fC0.a;
        C4103fC0.b(this.S);
        return UG2.a;
    }
}
