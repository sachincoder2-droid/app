package defpackage;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: renamed from: Ce2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0229Ce2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public SD0 S;
    public LinkedHashSet T;
    public Iterator U;
    public C3206br0 V;
    public long W;
    public int X;
    public int Y;
    public int Z;
    public /* synthetic */ Object a0;
    public final /* synthetic */ List b0;
    public final /* synthetic */ C0853Ie2 c0;
    public final /* synthetic */ String d0;
    public final /* synthetic */ boolean e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0229Ce2(List list, C0853Ie2 c0853Ie2, String str, boolean z, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.b0 = list;
        this.c0 = c0853Ie2;
        this.d0 = str;
        this.e0 = z;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0229Ce2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C0229Ce2 c0229Ce2 = new C0229Ce2(this.b0, this.c0, this.d0, this.e0, interfaceC4174fU);
        c0229Ce2.a0 = obj;
        return c0229Ce2;
    }

    /* JADX WARN: Code duplicated, block: B:166:0x0097 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x00ae A[Catch: all -> 0x005f, CancellationException -> 0x0064, TRY_ENTER, TRY_LEAVE, TryCatch #17 {CancellationException -> 0x0064, all -> 0x005f, blocks: (B:23:0x0091, B:28:0x00ae, B:14:0x005a), top: B:172:0x005a }] */
    /* JADX WARN: Code duplicated, block: B:31:0x00cb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:34:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:46:0x0112 A[Catch: all -> 0x0150, TryCatch #9 {all -> 0x0150, blocks: (B:44:0x0107, B:46:0x0112, B:47:0x0115), top: B:154:0x0107 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0115 A[Catch: all -> 0x0150, TRY_LEAVE, TryCatch #9 {all -> 0x0150, blocks: (B:44:0x0107, B:46:0x0112, B:47:0x0115), top: B:154:0x0107 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x0138 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:50:0x0139  */
    /* JADX WARN: Code duplicated, block: B:68:0x016b  */
    /* JADX WARN: Code duplicated, block: B:71:0x0172 A[Catch: all -> 0x018f, CancellationException -> 0x0197, TryCatch #19 {CancellationException -> 0x0197, all -> 0x018f, blocks: (B:66:0x0167, B:69:0x016c, B:71:0x0172, B:72:0x017c), top: B:168:0x0167 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x017c A[Catch: all -> 0x018f, CancellationException -> 0x0197, TRY_LEAVE, TryCatch #19 {CancellationException -> 0x0197, all -> 0x018f, blocks: (B:66:0x0167, B:69:0x016c, B:71:0x0172, B:72:0x017c), top: B:168:0x0167 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x0139 -> B:152:0x013b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:65:0x0165 -> B:52:0x013d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.AbstractC5337jp
    public final java.lang.Object u(java.lang.Object r29) {
        /*
            Method dump skipped, instruction units count: 629
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C0229Ce2.u(java.lang.Object):java.lang.Object");
    }
}
