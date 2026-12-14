package defpackage;

import com.getmaya.android.telemetry.OpsUploader;

/* JADX INFO: renamed from: kv1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5631kv1 extends AbstractC4710hU {
    public /* synthetic */ Object R;
    public final /* synthetic */ OpsUploader S;
    public int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5631kv1(OpsUploader opsUploader, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.S = opsUploader;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.R = obj;
        this.T |= Integer.MIN_VALUE;
        return this.S.f(this);
    }
}
