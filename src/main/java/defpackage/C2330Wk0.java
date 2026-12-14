package defpackage;

import android.accounts.Account;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.common.api.Scope;

/* JADX INFO: renamed from: Wk0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2330Wk0 extends AbstractC8329v0 {
    public static final Parcelable.Creator<C2330Wk0> CREATOR = new Jb3(2);
    public static final Scope[] c0 = new Scope[0];
    public static final C7958tc0[] d0 = new C7958tc0[0];
    public final int O;
    public final int P;
    public final int Q;
    public String R;
    public IBinder S;
    public Scope[] T;
    public Bundle U;
    public Account V;
    public C7958tc0[] W;
    public C7958tc0[] X;
    public final boolean Y;
    public final int Z;
    public boolean a0;
    public final String b0;

    public C2330Wk0(int i, int i2, int i3, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, C7958tc0[] c7958tc0Arr, C7958tc0[] c7958tc0Arr2, boolean z, int i4, boolean z2, String str2) {
        Account account2;
        Scope[] scopeArr2 = scopeArr == null ? c0 : scopeArr;
        Bundle bundle2 = bundle == null ? new Bundle() : bundle;
        C7958tc0[] c7958tc0Arr3 = d0;
        C7958tc0[] c7958tc0Arr4 = c7958tc0Arr == null ? c7958tc0Arr3 : c7958tc0Arr;
        c7958tc0Arr3 = c7958tc0Arr2 != null ? c7958tc0Arr2 : c7958tc0Arr3;
        this.O = i;
        this.P = i2;
        this.Q = i3;
        if ("com.google.android.gms".equals(str)) {
            this.R = "com.google.android.gms";
        } else {
            this.R = str;
        }
        if (i < 2) {
            account2 = null;
            if (iBinder != null) {
                int i5 = P1.b;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                IInterface c8259ui3 = iInterfaceQueryLocalInterface instanceof InterfaceC2062Tv0 ? (InterfaceC2062Tv0) iInterfaceQueryLocalInterface : new C8259ui3(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", 1);
                if (c8259ui3 != null) {
                    long jClearCallingIdentity = Binder.clearCallingIdentity();
                    try {
                        C8259ui3 c8259ui4 = (C8259ui3) c8259ui3;
                        Parcel parcelB = c8259ui4.b(c8259ui4.c(), 2);
                        Account account3 = (Account) M13.a(parcelB, Account.CREATOR);
                        parcelB.recycle();
                        Binder.restoreCallingIdentity(jClearCallingIdentity);
                        account2 = account3;
                    } catch (RemoteException unused) {
                        Binder.restoreCallingIdentity(jClearCallingIdentity);
                    } catch (Throwable th) {
                        Binder.restoreCallingIdentity(jClearCallingIdentity);
                        throw th;
                    }
                }
            }
        } else {
            this.S = iBinder;
            account2 = account;
        }
        this.V = account2;
        this.T = scopeArr2;
        this.U = bundle2;
        this.W = c7958tc0Arr4;
        this.X = c7958tc0Arr3;
        this.Y = z;
        this.Z = i4;
        this.a0 = z2;
        this.b0 = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        Jb3.a(this, parcel, i);
    }
}
