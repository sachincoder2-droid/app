package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.internal.a;

/* JADX INFO: renamed from: gZ2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4465gZ2 extends a {
    public final C5904lw2 z;

    public C4465gZ2(Context context, Looper looper, IN in, C5904lw2 c5904lw2, InterfaceC0259Cm0 interfaceC0259Cm0, InterfaceC0363Dm0 interfaceC0363Dm0) {
        super(context, looper, 270, in, interfaceC0259Cm0, interfaceC0363Dm0);
        this.z = c5904lw2;
    }

    @Override // defpackage.InterfaceC2509Yd
    public final int e() {
        return 203400000;
    }

    @Override // com.google.android.gms.common.internal.a
    public final IInterface n(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        return iInterfaceQueryLocalInterface instanceof C3127bZ2 ? (C3127bZ2) iInterfaceQueryLocalInterface : new C3127bZ2(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService", 0);
    }

    @Override // com.google.android.gms.common.internal.a
    public final C7958tc0[] o() {
        return AbstractC9172y73.b;
    }

    @Override // com.google.android.gms.common.internal.a
    public final Bundle p() {
        C5904lw2 c5904lw2 = this.z;
        c5904lw2.getClass();
        Bundle bundle = new Bundle();
        String str = c5904lw2.b;
        if (str != null) {
            bundle.putString("api", str);
        }
        return bundle;
    }

    @Override // com.google.android.gms.common.internal.a
    public final String r() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    @Override // com.google.android.gms.common.internal.a
    public final String s() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    @Override // com.google.android.gms.common.internal.a
    public final boolean t() {
        return true;
    }
}
