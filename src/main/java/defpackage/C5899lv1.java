package defpackage;

import android.content.Context;
import com.getmaya.android.telemetry.OpsUploader;
import java.util.List;

/* JADX INFO: renamed from: lv1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5899lv1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public Context S;
    public C4561gv1 T;
    public List U;
    public int V;
    public final /* synthetic */ OpsUploader W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5899lv1(OpsUploader opsUploader, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.W = opsUploader;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5899lv1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C5899lv1(this.W, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x009d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:43:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:47:0x00cd  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x009b -> B:36:0x009e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.AbstractC5337jp
    public final java.lang.Object u(java.lang.Object r8) {
        /*
            Method dump skipped, instruction units count: 222
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C5899lv1.u(java.lang.Object):java.lang.Object");
    }
}
