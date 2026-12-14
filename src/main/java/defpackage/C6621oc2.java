package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: oc2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6621oc2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public Iterator S;
    public int T;
    public final /* synthetic */ List U;
    public final /* synthetic */ C5281jc2 V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ InterfaceC6123mk1 X;
    public final /* synthetic */ InterfaceC6123mk1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6621oc2(ArrayList arrayList, C5281jc2 c5281jc2, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = arrayList;
        this.V = c5281jc2;
        this.W = interfaceC6123mk1;
        this.X = interfaceC6123mk2;
        this.Y = interfaceC6123mk3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C6621oc2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C6621oc2((ArrayList) this.U, this.V, this.W, this.X, this.Y, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0031  */
    /* JADX WARN: Code duplicated, block: B:13:0x0050 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:16:0x0055  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x004e -> B:14:0x0051). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:11:0x0031
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.AbstractC5337jp
    public final java.lang.Object u(java.lang.Object r9) {
        /*
            r8 = this;
            XU r0 = defpackage.XU.O
            int r1 = r8.T
            r2 = 0
            jc2 r3 = r8.V
            mk1 r4 = r8.W
            r5 = 1
            if (r1 == 0) goto L1c
            if (r1 != r5) goto L14
            java.util.Iterator r1 = r8.S
            defpackage.Gg3.i(r9)
            goto L51
        L14:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L1c:
            defpackage.Gg3.i(r9)
            r4.setValue(r2)
            java.util.List r9 = r8.U
            java.util.Iterator r9 = r9.iterator()
            r1 = r9
        L29:
            boolean r9 = r1.hasNext()
            mk1 r6 = r8.X
            if (r9 == 0) goto L62
            java.lang.Object r9 = r1.next()
            YC r9 = (defpackage.YC) r9
            java.lang.String r7 = r9.a
            r6.setValue(r7)
            r8.S = r1
            r8.T = r5
            r3.getClass()
            uX r6 = defpackage.AbstractC5651l00.b
            dc2 r7 = new dc2
            r7.<init>(r3, r9, r2)
            java.lang.Object r9 = defpackage.AbstractC5030if3.h(r6, r7, r8)
            if (r9 != r0) goto L51
            return r0
        L51:
            java.lang.String r9 = (java.lang.String) r9
            if (r9 == 0) goto L58
            r4.setValue(r9)
        L58:
            java.util.List r9 = r3.a()
            mk1 r6 = r8.Y
            r6.setValue(r9)
            goto L29
        L62:
            r6.setValue(r2)
            UG2 r9 = defpackage.UG2.a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C6621oc2.u(java.lang.Object):java.lang.Object");
    }
}
