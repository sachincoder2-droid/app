package defpackage;

import android.content.Context;
import com.getmaya.android.relay.SendToPcActivity;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class R42 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public Iterator T;
    public int U;
    public final /* synthetic */ List V;
    public final /* synthetic */ C5434kA1 W;
    public final /* synthetic */ Context X;
    public final /* synthetic */ SendToPcActivity Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public R42(List list, C5434kA1 c5434kA1, Context context, SendToPcActivity sendToPcActivity, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.V = list;
        this.W = c5434kA1;
        this.X = context;
        this.Y = sendToPcActivity;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((R42) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new R42(this.V, this.W, this.X, this.Y, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003a  */
    /* JADX WARN: Code duplicated, block: B:16:0x0054 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:17:0x0055  */
    /* JADX WARN: Code duplicated, block: B:20:0x005c  */
    /* JADX WARN: Code duplicated, block: B:22:0x006a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x006d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0068 -> B:7:0x0018). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x006d -> B:12:0x0032). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.AbstractC5337jp
    public final java.lang.Object u(java.lang.Object r14) {
        /*
            r13 = this;
            XU r0 = defpackage.XU.O
            int r1 = r13.U
            kA1 r2 = r13.W
            java.util.List r3 = r13.V
            r4 = 0
            r5 = 2
            r6 = 1
            if (r1 == 0) goto L2a
            if (r1 == r6) goto L22
            if (r1 != r5) goto L1a
            int r1 = r13.S
            java.util.Iterator r7 = r13.T
            defpackage.Gg3.i(r14)
        L18:
            r14 = r7
            goto L6b
        L1a:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L22:
            int r1 = r13.S
            java.util.Iterator r7 = r13.T
            defpackage.Gg3.i(r14)
            goto L58
        L2a:
            defpackage.Gg3.i(r14)
            java.util.Iterator r14 = r3.iterator()
            r1 = r4
        L32:
            boolean r7 = r14.hasNext()
            com.getmaya.android.relay.SendToPcActivity r8 = r13.Y
            if (r7 == 0) goto L6f
            java.lang.Object r7 = r14.next()
            android.net.Uri r7 = (android.net.Uri) r7
            uX r9 = defpackage.AbstractC5651l00.b
            Q42 r10 = new Q42
            r11 = 0
            r10.<init>(r8, r2, r7, r11)
            r13.T = r14
            r13.S = r1
            r13.U = r6
            java.lang.Object r7 = defpackage.AbstractC5030if3.h(r9, r10, r13)
            if (r7 != r0) goto L55
            return r0
        L55:
            r12 = r7
            r7 = r14
            r14 = r12
        L58:
            Az1 r14 = (defpackage.C0104Az1) r14
            if (r14 == 0) goto L6d
            r13.T = r7
            r13.S = r1
            r13.U = r5
            java.lang.String r8 = ""
            java.lang.Object r14 = r2.C(r14, r8, r13)
            if (r14 != r0) goto L18
            return r0
        L6b:
            int r1 = r1 + r6
            goto L32
        L6d:
            r14 = r7
            goto L32
        L6f:
            java.io.File r14 = defpackage.AbstractC3806e6.a
            int r14 = r3.size()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "PCFILE share sent="
            r0.<init>(r2)
            r0.append(r1)
            java.lang.String r2 = " of "
            r0.append(r2)
            r0.append(r14)
            java.lang.String r14 = r0.toString()
            defpackage.AbstractC3806e6.c(r14)
            android.content.Context r14 = r13.X
            if (r1 <= 0) goto La2
            java.lang.String r0 = java.lang.String.valueOf(r1)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            r1 = 2131823414(0x7f110b36, float:1.9279627E38)
            java.lang.String r0 = defpackage.AbstractC8765wc3.h(r14, r1, r0)
            goto Lab
        La2:
            r0 = 2131823415(0x7f110b37, float:1.927963E38)
            java.lang.Object[] r1 = new java.lang.Object[r4]
            java.lang.String r0 = defpackage.AbstractC8765wc3.h(r14, r0, r1)
        Lab:
            android.widget.Toast r14 = android.widget.Toast.makeText(r14, r0, r6)
            r14.show()
            r8.finish()
            UG2 r14 = defpackage.UG2.a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.R42.u(java.lang.Object):java.lang.Object");
    }
}
