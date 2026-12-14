package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: uy1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8322uy1 extends AbstractC4526gm2 implements Parcelable, InterfaceC1276Mg2, InterfaceC6123mk1, InterfaceC2232Vl2 {
    public static final Parcelable.Creator<C8322uy1> CREATOR = new F2(7);
    public C1069Kg2 P;

    public C8322uy1(int i) {
        C1069Kg2 c1069Kg2 = new C1069Kg2(i);
        if (AbstractC0757Hg2.a.i() != null) {
            C1069Kg2 c1069Kg3 = new C1069Kg2(i);
            c1069Kg3.a = 1;
            c1069Kg2.b = c1069Kg3;
        }
        this.P = c1069Kg2;
    }

    @Override // defpackage.InterfaceC1276Mg2
    public final InterfaceC1484Og2 b() {
        return H53.Y;
    }

    @Override // defpackage.InterfaceC4258fm2
    public final AbstractC5061im2 d() {
        return this.P;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // defpackage.InterfaceC4258fm2
    public final AbstractC5061im2 e(AbstractC5061im2 abstractC5061im2, AbstractC5061im2 abstractC5061im3, AbstractC5061im2 abstractC5061im4) {
        if (((C1069Kg2) abstractC5061im3).c == ((C1069Kg2) abstractC5061im4).c) {
            return abstractC5061im3;
        }
        return null;
    }

    @Override // defpackage.InterfaceC4258fm2
    public final void f(AbstractC5061im2 abstractC5061im2) {
        this.P = (C1069Kg2) abstractC5061im2;
    }

    @Override // defpackage.InterfaceC2232Vl2
    public Object getValue() {
        return Integer.valueOf(h());
    }

    public final int h() {
        return ((C1069Kg2) AbstractC0757Hg2.t(this.P, this)).c;
    }

    public final void i(int i) {
        AbstractC0133Bg2 abstractC0133Bg2K;
        C1069Kg2 c1069Kg2 = (C1069Kg2) AbstractC0757Hg2.i(this.P);
        if (c1069Kg2.c != i) {
            C1069Kg2 c1069Kg3 = this.P;
            synchronized (AbstractC0757Hg2.b) {
                abstractC0133Bg2K = AbstractC0757Hg2.k();
                ((C1069Kg2) AbstractC0757Hg2.o(c1069Kg3, this, abstractC0133Bg2K, c1069Kg2)).c = i;
            }
            AbstractC0757Hg2.n(abstractC0133Bg2K, this);
        }
    }

    @Override // defpackage.InterfaceC6123mk1
    public void setValue(Object obj) {
        i(((Number) obj).intValue());
    }

    public final String toString() {
        return "MutableIntState(value=" + ((C1069Kg2) AbstractC0757Hg2.i(this.P)).c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(h());
    }
}
