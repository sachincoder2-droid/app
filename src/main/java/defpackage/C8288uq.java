package defpackage;

import android.bluetooth.BluetoothGattCharacteristic;

/* JADX INFO: renamed from: uq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8288uq extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public InterfaceC3201bq S;
    public int T;
    public final /* synthetic */ C8824wq U;
    public final /* synthetic */ BluetoothGattCharacteristic V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8288uq(C8824wq c8824wq, InterfaceC4174fU interfaceC4174fU, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        super(2, interfaceC4174fU);
        this.U = c8824wq;
        this.V = bluetoothGattCharacteristic;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8288uq) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C8288uq(this.U, interfaceC4174fU, this.V);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001e  */
    /* JADX WARN: Code duplicated, block: B:12:0x002c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:15:0x0033  */
    /* JADX WARN: Code duplicated, block: B:20:0x003f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x002a -> B:13:0x002d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x001e
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.AbstractC5337jp
    public final java.lang.Object u(java.lang.Object r7) {
        /*
            r6 = this;
            XU r0 = defpackage.XU.O
            int r1 = r6.T
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L18
            if (r1 != r3) goto L10
            bq r1 = r6.S
            defpackage.Gg3.i(r7)
            goto L2d
        L10:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L18:
            defpackage.Gg3.i(r7)
            r1 = r2
        L1c:
            if (r1 != 0) goto L52
            wq r7 = r6.U
            Tt r7 = r7.c
            r6.S = r1
            r6.T = r3
            java.lang.Object r7 = r7.n(r6)
            if (r7 != r0) goto L2d
            return r0
        L2d:
            bq r7 = (defpackage.InterfaceC3201bq) r7
            boolean r4 = r7 instanceof defpackage.C2349Wp
            if (r4 == 0) goto L3b
            r4 = r7
            Wp r4 = (defpackage.C2349Wp) r4
            boolean r4 = r4.a
            if (r4 != 0) goto L3b
            return r2
        L3b:
            boolean r4 = r7 instanceof defpackage.C2933aq
            if (r4 == 0) goto L1c
            r4 = r7
            aq r4 = (defpackage.C2933aq) r4
            java.util.UUID r4 = r4.a
            android.bluetooth.BluetoothGattCharacteristic r5 = r6.V
            java.util.UUID r5 = r5.getUuid()
            boolean r4 = defpackage.AbstractC2894ag3.b(r4, r5)
            if (r4 == 0) goto L1c
            r1 = r7
            goto L1c
        L52:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C8288uq.u(java.lang.Object):java.lang.Object");
    }
}
