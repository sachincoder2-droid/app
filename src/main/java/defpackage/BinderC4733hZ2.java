package defpackage;

import com.google.android.gms.common.api.Status;

/* JADX INFO: renamed from: hZ2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC4733hZ2 extends AbstractBinderC9014xY2 {
    public final /* synthetic */ int b;
    public final /* synthetic */ C2272Vv2 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BinderC4733hZ2(C2272Vv2 c2272Vv2, int i) {
        super("com.google.android.gms.common.moduleinstall.internal.IModuleInstallCallbacks", 0);
        this.b = i;
        this.c = c2272Vv2;
    }

    @Override // defpackage.AbstractBinderC9014xY2, defpackage.TY2
    public void d(Status status, C5043ii1 c5043ii1) {
        switch (this.b) {
            case 0:
                N83.o(status, c5043ii1, this.c);
                break;
            default:
                super.d(status, c5043ii1);
                break;
        }
    }

    @Override // defpackage.AbstractBinderC9014xY2, defpackage.TY2
    public void e(Status status, C5578ki1 c5578ki1) {
        switch (this.b) {
            case 1:
                N83.o(status, c5578ki1, this.c);
                break;
            default:
                super.e(status, c5578ki1);
                break;
        }
    }
}
