package defpackage;

import android.content.Context;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: renamed from: kT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5508kT extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public Context S;
    public String T;
    public XS U;
    public Collection V;
    public Iterator W;
    public int X;
    public int Y;
    public final /* synthetic */ XS Z;
    public final /* synthetic */ Context a0;
    public final /* synthetic */ String b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5508kT(XS xs, Context context, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.Z = xs;
        this.a0 = context;
        this.b0 = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5508kT) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C5508kT(this.Z, this.a0, this.b0, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0067  */
    /* JADX WARN: Code duplicated, block: B:21:0x006f  */
    /* JADX WARN: Code duplicated, block: B:24:0x008c  */
    /* JADX WARN: Code duplicated, block: B:28:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:31:0x00e3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:35:0x00e9  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00e4 -> B:33:0x00e5). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.AbstractC5337jp
    public final java.lang.Object u(java.lang.Object r35) {
        /*
            Method dump skipped, instruction units count: 437
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C5508kT.u(java.lang.Object):java.lang.Object");
    }
}
