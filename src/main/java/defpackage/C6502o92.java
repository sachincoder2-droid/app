package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: o92, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C6502o92 extends AbstractC1386Ni0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int W;
    public final /* synthetic */ Context X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6502o92(Context context, int i) {
        super(1, PU0.class, "granted", "PermissionsStep$granted(Landroid/content/Context;Ljava/lang/String;)Z", 0);
        this.W = i;
        switch (i) {
            case 1:
                this.X = context;
                super(1, PU0.class, "granted", "PermissionsStep$granted(Landroid/content/Context;Ljava/lang/String;)Z", 0);
                break;
            default:
                this.X = context;
                break;
        }
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.W) {
            case 0:
                return Boolean.valueOf(AbstractC4986iW.d(this.X, (String) obj) == 0);
            default:
                return Boolean.valueOf(AbstractC4986iW.d(this.X, (String) obj) == 0);
        }
    }
}
