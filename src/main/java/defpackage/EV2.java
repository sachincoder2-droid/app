package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
public final class EV2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public C1533Ot S;
    public int T;
    public /* synthetic */ Object U;
    public final /* synthetic */ ContentResolver V;
    public final /* synthetic */ Uri W;
    public final /* synthetic */ KV X;
    public final /* synthetic */ InterfaceC8659wD Y;
    public final /* synthetic */ Context Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EV2(ContentResolver contentResolver, Uri uri, KV kv, C2053Tt c2053Tt, Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.V = contentResolver;
        this.W = uri;
        this.X = kv;
        this.Y = c2053Tt;
        this.Z = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((EV2) r((InterfaceC4174fU) obj2, (InterfaceC9576ze0) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        EV2 ev2 = new EV2(this.V, this.W, this.X, (C2053Tt) this.Y, this.Z, interfaceC4174fU);
        ev2.U = obj;
        return ev2;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x004e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x004f  */
    /* JADX WARN: Code duplicated, block: B:24:0x005a A[Catch: all -> 0x001b, TRY_LEAVE, TryCatch #0 {all -> 0x001b, blocks: (B:7:0x0016, B:18:0x0042, B:22:0x0052, B:24:0x005a, B:14:0x002b, B:17:0x003c), top: B:31:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:26:0x007c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x007d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x007a -> B:8:0x0019). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.AbstractC5337jp
    public final java.lang.Object u(java.lang.Object r11) {
        /*
            r10 = this;
            XU r0 = defpackage.XU.O
            int r1 = r10.T
            r2 = 2
            r3 = 1
            KV r4 = r10.X
            android.content.ContentResolver r5 = r10.V
            if (r1 == 0) goto L2f
            if (r1 == r3) goto L25
            if (r1 != r2) goto L1d
            Ot r1 = r10.S
            java.lang.Object r6 = r10.U
            ze0 r6 = (defpackage.InterfaceC9576ze0) r6
            defpackage.Gg3.i(r11)     // Catch: java.lang.Throwable -> L1b
        L19:
            r11 = r6
            goto L42
        L1b:
            r11 = move-exception
            goto L83
        L1d:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L25:
            Ot r1 = r10.S
            java.lang.Object r6 = r10.U
            ze0 r6 = (defpackage.InterfaceC9576ze0) r6
            defpackage.Gg3.i(r11)     // Catch: java.lang.Throwable -> L1b
            goto L52
        L2f:
            defpackage.Gg3.i(r11)
            java.lang.Object r11 = r10.U
            ze0 r11 = (defpackage.InterfaceC9576ze0) r11
            android.net.Uri r1 = r10.W
            r6 = 0
            r5.registerContentObserver(r1, r6, r4)
            wD r1 = r10.Y     // Catch: java.lang.Throwable -> L1b
            Ot r1 = r1.iterator()     // Catch: java.lang.Throwable -> L1b
        L42:
            r10.U = r11     // Catch: java.lang.Throwable -> L1b
            r10.S = r1     // Catch: java.lang.Throwable -> L1b
            r10.T = r3     // Catch: java.lang.Throwable -> L1b
            java.lang.Object r6 = r1.b(r10)     // Catch: java.lang.Throwable -> L1b
            if (r6 != r0) goto L4f
            return r0
        L4f:
            r9 = r6
            r6 = r11
            r11 = r9
        L52:
            java.lang.Boolean r11 = (java.lang.Boolean) r11     // Catch: java.lang.Throwable -> L1b
            boolean r11 = r11.booleanValue()     // Catch: java.lang.Throwable -> L1b
            if (r11 == 0) goto L7d
            r1.c()     // Catch: java.lang.Throwable -> L1b
            android.content.Context r11 = r10.Z     // Catch: java.lang.Throwable -> L1b
            android.content.ContentResolver r11 = r11.getContentResolver()     // Catch: java.lang.Throwable -> L1b
            java.lang.String r7 = "animator_duration_scale"
            r8 = 1065353216(0x3f800000, float:1.0)
            float r11 = android.provider.Settings.Global.getFloat(r11, r7, r8)     // Catch: java.lang.Throwable -> L1b
            java.lang.Float r7 = new java.lang.Float     // Catch: java.lang.Throwable -> L1b
            r7.<init>(r11)     // Catch: java.lang.Throwable -> L1b
            r10.U = r6     // Catch: java.lang.Throwable -> L1b
            r10.S = r1     // Catch: java.lang.Throwable -> L1b
            r10.T = r2     // Catch: java.lang.Throwable -> L1b
            java.lang.Object r11 = r6.p(r7, r10)     // Catch: java.lang.Throwable -> L1b
            if (r11 != r0) goto L19
            return r0
        L7d:
            r5.unregisterContentObserver(r4)
            UG2 r11 = defpackage.UG2.a
            return r11
        L83:
            r5.unregisterContentObserver(r4)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.EV2.u(java.lang.Object):java.lang.Object");
    }
}
