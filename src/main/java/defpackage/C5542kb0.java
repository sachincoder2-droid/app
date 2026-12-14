package defpackage;

import android.content.Context;
import java.util.Iterator;

/* JADX INFO: renamed from: kb0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5542kb0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public String S;
    public Iterator T;
    public C3669db0 U;
    public long V;
    public int W;
    public /* synthetic */ Object X;
    public final /* synthetic */ Context Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5542kb0(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.Y = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5542kb0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C5542kb0 c5542kb0 = new C5542kb0(this.Y, interfaceC4174fU);
        c5542kb0.X = obj;
        return c5542kb0;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0075  */
    /* JADX WARN: Code duplicated, block: B:21:0x0090 A[LOOP:0: B:17:0x006f->B:21:0x0090, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:24:0x00ed A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x00ee A[EDGE_INSN: B:25:0x00ee->B:26:0x00f3 BREAK  A[LOOP:0: B:17:0x006f->B:21:0x0090]] */
    /* JADX WARN: Code duplicated, block: B:40:0x0095 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00ee -> B:26:0x00f3). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.AbstractC5337jp
    public final java.lang.Object u(java.lang.Object r27) {
        /*
            Method dump skipped, instruction units count: 335
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C5542kb0.u(java.lang.Object):java.lang.Object");
    }
}
