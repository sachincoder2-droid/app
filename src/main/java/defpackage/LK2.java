package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;

/* JADX INFO: loaded from: classes.dex */
public final class LK2 implements InterfaceC9484zI0 {
    public final C4365gA2 b;
    public final int c;
    public final DE2 d;
    public final InterfaceC0035Ai0 e;

    public LK2(C4365gA2 c4365gA2, int i, DE2 de2, InterfaceC0035Ai0 interfaceC0035Ai0) {
        this.b = c4365gA2;
        this.c = i;
        this.d = de2;
        this.e = interfaceC0035Ai0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LK2)) {
            return false;
        }
        LK2 lk2 = (LK2) obj;
        return AbstractC2894ag3.b(this.b, lk2.b) && this.c == lk2.c && AbstractC2894ag3.b(this.d, lk2.d) && AbstractC2894ag3.b(this.e, lk2.e);
    }

    @Override // defpackage.InterfaceC9484zI0
    public final InterfaceC2877ad1 h(InterfaceC3145bd1 interfaceC3145bd1, InterfaceC2299Wc1 interfaceC2299Wc1, long j) {
        AbstractC4380gE1 abstractC4380gE1B = interfaceC2299Wc1.b(C5772lS.b(j, 0, 0, 0, Reader.READ_DONE, 7));
        int iMin = Math.min(abstractC4380gE1B.P, C5772lS.h(j));
        return interfaceC3145bd1.q(abstractC4380gE1B.O, iMin, R50.O, new QY(interfaceC3145bd1, this, abstractC4380gE1B, iMin, 6));
    }

    public final int hashCode() {
        return this.e.hashCode() + ((this.d.hashCode() + AbstractC0707Gu0.q(this.c, this.b.hashCode() * 31, 31)) * 31);
    }

    public final String toString() {
        return "VerticalScrollLayoutModifier(scrollerPosition=" + this.b + ", cursorOffset=" + this.c + ", transformedText=" + this.d + ", textLayoutResultProvider=" + this.e + ')';
    }
}
