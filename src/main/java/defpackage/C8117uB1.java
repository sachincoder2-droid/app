package defpackage;

import android.content.Context;
import android.content.Intent;
import android.media.projection.MediaProjectionManager;
import android.net.Uri;

/* JADX INFO: renamed from: uB1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8117uB1 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P = 0;
    public final /* synthetic */ Context Q;
    public final /* synthetic */ BU0 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8117uB1(NM nm, Context context, BU0 bu0) {
        super(0);
        this.Q = context;
        this.R = bu0;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        Object nu1;
        UG2 ug2 = UG2.a;
        Context context = this.Q;
        BU0 bu0 = this.R;
        switch (this.P) {
            case 0:
                try {
                    bu0.f(((MediaProjectionManager) context.getSystemService("media_projection")).createScreenCaptureIntent());
                } catch (Throwable unused) {
                }
                break;
            default:
                if (!context.getPackageManager().canRequestPackageInstalls()) {
                    try {
                        bu0.f(new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES", Uri.parse("package:" + context.getPackageName())));
                        nu1 = ug2;
                    } catch (Throwable th) {
                        nu1 = new NU1(th);
                    }
                    if (OU1.a(nu1) != null) {
                        try {
                            context.startActivity(new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES", Uri.parse("package:" + context.getPackageName())).addFlags(268435456));
                        } catch (Throwable unused2) {
                        }
                    }
                } else {
                    C3770dy2 c3770dy2 = C3770dy2.a;
                    C3770dy2.e(context, context);
                }
                break;
        }
        return ug2;
        return ug2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8117uB1(Context context, BU0 bu0) {
        super(0);
        this.Q = context;
        this.R = bu0;
    }
}
