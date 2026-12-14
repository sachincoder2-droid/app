package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* JADX INFO: renamed from: p93, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC6771p93 extends CY2 implements InterfaceC7410rZ2 {
    public final int b;

    public AbstractBinderC6771p93(byte[] bArr) {
        super("com.google.android.gms.common.internal.ICertData", 1);
        if (bArr.length != 25) {
            throw new IllegalArgumentException();
        }
        this.b = Arrays.hashCode(bArr);
    }

    public static byte[] h(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError(e);
        }
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof InterfaceC7410rZ2)) {
            try {
                InterfaceC7410rZ2 interfaceC7410rZ2 = (InterfaceC7410rZ2) obj;
                if (((AbstractBinderC6771p93) interfaceC7410rZ2).b != this.b) {
                    return false;
                }
                return Arrays.equals(i(), (byte[]) BinderC9626zp1.i(new BinderC9626zp1(((AbstractBinderC6771p93) interfaceC7410rZ2).i())));
            } catch (RemoteException unused) {
            }
        }
        return false;
    }

    @Override // defpackage.CY2
    public final boolean g(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            BinderC9626zp1 binderC9626zp1 = new BinderC9626zp1(i());
            parcel2.writeNoException();
            M13.c(parcel2, binderC9626zp1);
        } else {
            if (i != 2) {
                return false;
            }
            parcel2.writeNoException();
            parcel2.writeInt(this.b);
        }
        return true;
    }

    public final int hashCode() {
        return this.b;
    }

    public abstract byte[] i();
}
