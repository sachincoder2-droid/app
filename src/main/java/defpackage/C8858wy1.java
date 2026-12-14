package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: wy1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8858wy1 implements Parcelable.ClassLoaderCreator {
    public final /* synthetic */ int a;

    public /* synthetic */ C8858wy1(int i) {
        this.a = i;
    }

    public static C9126xy1 a(Parcel parcel, ClassLoader classLoader) {
        InterfaceC1484Og2 interfaceC1484Og2;
        if (classLoader == null) {
            classLoader = C8858wy1.class.getClassLoader();
        }
        Object value = parcel.readValue(classLoader);
        int i = parcel.readInt();
        if (i == 0) {
            interfaceC1484Og2 = C8770wd3.X;
        } else if (i == 1) {
            interfaceC1484Og2 = H53.Y;
        } else {
            if (i != 2) {
                throw new IllegalStateException(AbstractC1329Mu.g("Unsupported MutableState policy ", i, " was restored"));
            }
            interfaceC1484Og2 = C0675Gm0.b0;
        }
        return new C9126xy1(value, interfaceC1484Og2);
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        switch (this.a) {
            case 0:
                return a(parcel, classLoader);
            case 1:
                if (parcel.readParcelable(classLoader) == null) {
                    return AbstractC8596w.P;
                }
                throw new IllegalStateException("superState must be null");
            case 2:
                return new C3522d22(parcel, classLoader);
            default:
                return new KC2(parcel, classLoader);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new C9126xy1[i];
            case 1:
                return new AbstractC8596w[i];
            case 2:
                return new C3522d22[i];
            default:
                return new KC2[i];
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                return a(parcel, null);
            case 1:
                if (parcel.readParcelable(null) == null) {
                    return AbstractC8596w.P;
                }
                throw new IllegalStateException("superState must be null");
            case 2:
                return new C3522d22(parcel, null);
            default:
                return new KC2(parcel, null);
        }
    }
}
