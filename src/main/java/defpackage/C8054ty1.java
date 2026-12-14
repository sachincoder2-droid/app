package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: ty1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8054ty1 extends AbstractC4526gm2 implements Parcelable, InterfaceC1276Mg2, InterfaceC6123mk1, InterfaceC2232Vl2 {
    public static final Parcelable.Creator<C8054ty1> CREATOR = new F2(6);
    public C0965Jg2 P;

    public C8054ty1(float f) {
        C0965Jg2 c0965Jg2 = new C0965Jg2(f);
        if (AbstractC0757Hg2.a.i() != null) {
            C0965Jg2 c0965Jg3 = new C0965Jg2(f);
            c0965Jg3.a = 1;
            c0965Jg2.b = c0965Jg3;
        }
        this.P = c0965Jg2;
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
        if (((C0965Jg2) abstractC5061im3).c == ((C0965Jg2) abstractC5061im4).c) {
            return abstractC5061im3;
        }
        return null;
    }

    @Override // defpackage.InterfaceC4258fm2
    public final void f(AbstractC5061im2 abstractC5061im2) {
        this.P = (C0965Jg2) abstractC5061im2;
    }

    @Override // defpackage.InterfaceC2232Vl2
    public Object getValue() {
        return Float.valueOf(h());
    }

    public final float h() {
        return ((C0965Jg2) AbstractC0757Hg2.t(this.P, this)).c;
    }

    public final void i(float f) {
        AbstractC0133Bg2 abstractC0133Bg2K;
        C0965Jg2 c0965Jg2 = (C0965Jg2) AbstractC0757Hg2.i(this.P);
        if (c0965Jg2.c == f) {
            return;
        }
        C0965Jg2 c0965Jg3 = this.P;
        synchronized (AbstractC0757Hg2.b) {
            abstractC0133Bg2K = AbstractC0757Hg2.k();
            ((C0965Jg2) AbstractC0757Hg2.o(c0965Jg3, this, abstractC0133Bg2K, c0965Jg2)).c = f;
        }
        AbstractC0757Hg2.n(abstractC0133Bg2K, this);
    }

    @Override // defpackage.InterfaceC6123mk1
    public void setValue(Object obj) {
        i(((Number) obj).floatValue());
    }

    public final String toString() {
        return "MutableFloatState(value=" + ((C0965Jg2) AbstractC0757Hg2.i(this.P)).c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(h());
    }
}
