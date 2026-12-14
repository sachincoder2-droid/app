package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: vy1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8590vy1 extends AbstractC4526gm2 implements Parcelable, InterfaceC1276Mg2, InterfaceC6123mk1, InterfaceC2232Vl2 {
    public static final Parcelable.Creator<C8590vy1> CREATOR = new F2(8);
    public C1173Lg2 P;

    public C8590vy1(long j) {
        C1173Lg2 c1173Lg2 = new C1173Lg2(j);
        if (AbstractC0757Hg2.a.i() != null) {
            C1173Lg2 c1173Lg3 = new C1173Lg2(j);
            c1173Lg3.a = 1;
            c1173Lg2.b = c1173Lg3;
        }
        this.P = c1173Lg2;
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
        if (((C1173Lg2) abstractC5061im3).c == ((C1173Lg2) abstractC5061im4).c) {
            return abstractC5061im3;
        }
        return null;
    }

    @Override // defpackage.InterfaceC4258fm2
    public final void f(AbstractC5061im2 abstractC5061im2) {
        this.P = (C1173Lg2) abstractC5061im2;
    }

    @Override // defpackage.InterfaceC2232Vl2
    public Object getValue() {
        return Long.valueOf(h());
    }

    public final long h() {
        return ((C1173Lg2) AbstractC0757Hg2.t(this.P, this)).c;
    }

    public final void i(long j) {
        AbstractC0133Bg2 abstractC0133Bg2K;
        C1173Lg2 c1173Lg2 = (C1173Lg2) AbstractC0757Hg2.i(this.P);
        if (c1173Lg2.c != j) {
            C1173Lg2 c1173Lg3 = this.P;
            synchronized (AbstractC0757Hg2.b) {
                abstractC0133Bg2K = AbstractC0757Hg2.k();
                ((C1173Lg2) AbstractC0757Hg2.o(c1173Lg3, this, abstractC0133Bg2K, c1173Lg2)).c = j;
            }
            AbstractC0757Hg2.n(abstractC0133Bg2K, this);
        }
    }

    @Override // defpackage.InterfaceC6123mk1
    public void setValue(Object obj) {
        i(((Number) obj).longValue());
    }

    public final String toString() {
        return "MutableLongState(value=" + ((C1173Lg2) AbstractC0757Hg2.i(this.P)).c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(h());
    }
}
