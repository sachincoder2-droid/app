package defpackage;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.internal.a;
import org.json.JSONException;

/* JADX INFO: renamed from: wa2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8754wa2 extends a implements InterfaceC2509Yd {
    public static final /* synthetic */ int D = 0;
    public final IN A;
    public final Bundle B;
    public final Integer C;
    public final boolean z;

    public C8754wa2(Context context, Looper looper, IN in, Bundle bundle, InterfaceC0259Cm0 interfaceC0259Cm0, InterfaceC0363Dm0 interfaceC0363Dm0) {
        super(context, looper, 44, in, interfaceC0259Cm0, interfaceC0363Dm0);
        this.z = true;
        this.A = in;
        this.B = bundle;
        this.C = (Integer) in.g;
    }

    @Override // defpackage.InterfaceC2509Yd
    public final int e() {
        return 12451000;
    }

    @Override // com.google.android.gms.common.internal.a, defpackage.InterfaceC2509Yd
    public final boolean l() {
        return this.z;
    }

    @Override // com.google.android.gms.common.internal.a
    public final IInterface n(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        return iInterfaceQueryLocalInterface instanceof VY2 ? (VY2) iInterfaceQueryLocalInterface : new VY2(iBinder, "com.google.android.gms.signin.internal.ISignInService", 0);
    }

    @Override // com.google.android.gms.common.internal.a
    public final Bundle p() {
        IN in = this.A;
        boolean zEquals = this.c.getPackageName().equals((String) in.d);
        Bundle bundle = this.B;
        if (!zEquals) {
            bundle.putString("com.google.android.gms.signin.internal.realClientPackageName", (String) in.d);
        }
        return bundle;
    }

    @Override // com.google.android.gms.common.internal.a
    public final String r() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    @Override // com.google.android.gms.common.internal.a
    public final String s() {
        return "com.google.android.gms.signin.service.START";
    }

    public final void w() {
        i(new LW1(this, 8));
    }

    public final void x(SY2 sy2) {
        GoogleSignInAccount googleSignInAccountA;
        Je3.i(sy2, "Expecting a valid ISignInCallbacks");
        try {
            try {
                Account account = (Account) this.A.a;
                if (account == null) {
                    account = new Account("<<default account>>", "com.google");
                }
                if ("<<default account>>".equals(account.name)) {
                    C0157Bm2 c0157Bm2A = C0157Bm2.a(this.c);
                    String strB = c0157Bm2A.b("defaultGoogleSignInAccount");
                    if (!TextUtils.isEmpty(strB)) {
                        String strB2 = c0157Bm2A.b("googleSignInAccount:" + strB);
                        if (strB2 != null) {
                            try {
                                googleSignInAccountA = GoogleSignInAccount.a(strB2);
                            } catch (JSONException unused) {
                                googleSignInAccountA = null;
                            }
                        }
                    }
                    googleSignInAccountA = null;
                } else {
                    googleSignInAccountA = null;
                }
                Integer num = this.C;
                Je3.h(num);
                C5001iZ2 c5001iZ2 = new C5001iZ2(2, account, num.intValue(), googleSignInAccountA);
                VY2 vy2 = (VY2) q();
                C3394cZ2 c3394cZ2 = new C3394cZ2(1, c5001iZ2);
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.writeInterfaceToken(vy2.c);
                IY2.c(parcelObtain, c3394cZ2);
                IY2.d(parcelObtain, sy2);
                vy2.a(parcelObtain, 12);
            } catch (RemoteException unused2) {
            }
        } catch (RemoteException unused3) {
            OY2 oy2 = (OY2) sy2;
            oy2.c.post(new RunnableC2218Vi0((Object) oy2, (Object) new C3662dZ2(1, new VQ(8, null), null), false, 17));
        }
    }
}
