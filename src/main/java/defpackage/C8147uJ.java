package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: uJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8147uJ extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public ArrayList S;
    public ArrayList T;
    public Context U;
    public C5468kJ V;
    public Iterator W;
    public String X;
    public int Y;
    public final /* synthetic */ List Z;
    public final /* synthetic */ Context a0;
    public final /* synthetic */ C5468kJ b0;
    public final /* synthetic */ InterfaceC6123mk1 c0;
    public final /* synthetic */ InterfaceC6123mk1 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8147uJ(List list, Context context, C5468kJ c5468kJ, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.Z = list;
        this.a0 = context;
        this.b0 = c5468kJ;
        this.c0 = interfaceC6123mk1;
        this.d0 = interfaceC6123mk2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8147uJ) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C8147uJ(this.Z, this.a0, this.b0, this.c0, this.d0, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0050  */
    /* JADX WARN: Code duplicated, block: B:18:0x0079 A[Catch: all -> 0x0084, TryCatch #0 {all -> 0x0084, blocks: (B:16:0x0071, B:18:0x0079, B:20:0x007f), top: B:69:0x0071, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x0087  */
    /* JADX WARN: Code duplicated, block: B:34:0x0095  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:43:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:52:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:60:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:69:0x0071 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x00e3 -> B:58:0x00e6). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:40:0x00a5
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.AbstractC5337jp
    public final java.lang.Object u(java.lang.Object r19) {
        /*
            Method dump skipped, instruction units count: 296
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C8147uJ.u(java.lang.Object):java.lang.Object");
    }
}
