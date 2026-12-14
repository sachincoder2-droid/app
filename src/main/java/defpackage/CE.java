package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class CE extends MU1 implements InterfaceC0555Fi0 {
    public C9489zJ1 Q;
    public InterfaceC0139Bi0 R;
    public float S;
    public float T;
    public int U;
    public int V;
    public int W;
    public long X;
    public int Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ boolean a0;
    public final /* synthetic */ InterfaceC2232Vl2 b0;
    public final /* synthetic */ InterfaceC2232Vl2 c0;
    public final /* synthetic */ C8322uy1 d0;
    public final /* synthetic */ InterfaceC6123mk1 e0;
    public final /* synthetic */ C8322uy1 f0;
    public final /* synthetic */ InterfaceC6123mk1 g0;
    public final /* synthetic */ C8322uy1 h0;
    public final /* synthetic */ InterfaceC2232Vl2 i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CE(boolean z, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, C8322uy1 c8322uy1, InterfaceC6123mk1 interfaceC6123mk3, C8322uy1 c8322uy2, InterfaceC6123mk1 interfaceC6123mk4, C8322uy1 c8322uy3, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.a0 = z;
        this.b0 = interfaceC6123mk1;
        this.c0 = interfaceC6123mk2;
        this.d0 = c8322uy1;
        this.e0 = interfaceC6123mk3;
        this.f0 = c8322uy2;
        this.g0 = interfaceC6123mk4;
        this.h0 = c8322uy3;
        this.i0 = interfaceC6123mk5;
    }

    public static final boolean x(InterfaceC6123mk1 interfaceC6123mk1, C8322uy1 c8322uy1, InterfaceC6123mk1 interfaceC6123mk2, C8322uy1 c8322uy2, InterfaceC6123mk1 interfaceC6123mk3, int i, int i2, boolean z) {
        int i3 = GE.c;
        List list = (List) interfaceC6123mk1.getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            int iIntValue = ((Number) obj).intValue();
            if ((iIntValue & 63) == i && ((iIntValue >> 6) & 63) == i2) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        GE.b(-1, c8322uy1);
        if (arrayList.size() > 1) {
            interfaceC6123mk2.setValue(arrayList);
            return true;
        }
        if (z) {
            c8322uy2.i(((Number) arrayList.get(0)).intValue());
        }
        ((InterfaceC0139Bi0) interfaceC6123mk3.getValue()).k(arrayList.get(0));
        return true;
    }

    public static final int y(float f, float f2, boolean z, long j) {
        int iE = (int) ((C1935Sp1.e(j) - f) / f2);
        int iF = (int) ((C1935Sp1.f(j) - f) / f2);
        if (C1935Sp1.e(j) < f || C1935Sp1.f(j) < f || iE < 0 || iE >= 8 || iF < 0 || iF >= 8) {
            return -1;
        }
        if (z) {
            iE = 7 - iE;
        }
        if (!z) {
            iF = 7 - iF;
        }
        return (iF * 8) + iE;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((CE) r((InterfaceC4174fU) obj2, (C3204bq2) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        CE ce = new CE(this.a0, (InterfaceC6123mk1) this.b0, (InterfaceC6123mk1) this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, (InterfaceC6123mk1) this.i0, interfaceC4174fU);
        ce.Z = obj;
        return ce;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00e3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:37:0x0103  */
    /* JADX WARN: Code duplicated, block: B:39:0x010d  */
    /* JADX WARN: Code duplicated, block: B:41:0x0115  */
    /* JADX WARN: Code duplicated, block: B:44:0x0120  */
    /* JADX WARN: Code duplicated, block: B:48:0x0155  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00e1 -> B:34:0x00e4). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.AbstractC5337jp
    public final java.lang.Object u(java.lang.Object r33) {
        /*
            Method dump skipped, instruction units count: 483
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.CE.u(java.lang.Object):java.lang.Object");
    }
}
