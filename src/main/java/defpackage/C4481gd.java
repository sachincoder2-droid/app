package defpackage;

import java.util.List;

/* JADX INFO: renamed from: gd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4481gd implements InterfaceC2611Zc1 {
    public final C5819ld a;

    public C4481gd(C5819ld c5819ld) {
        this.a = c5819ld;
    }

    @Override // defpackage.InterfaceC2611Zc1
    public final int a(JC0 jc0, List list, int i) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(((InterfaceC2299Wc1) list.get(0)).e(i));
            int iF = AbstractC6820pM.f(list);
            int i2 = 1;
            if (1 <= iF) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((InterfaceC2299Wc1) list.get(i2)).e(i));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i2 == iF) {
                        break;
                    }
                    i2++;
                }
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Override // defpackage.InterfaceC2611Zc1
    public final int b(JC0 jc0, List list, int i) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(((InterfaceC2299Wc1) list.get(0)).Z(i));
            int iF = AbstractC6820pM.f(list);
            int i2 = 1;
            if (1 <= iF) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((InterfaceC2299Wc1) list.get(i2)).Z(i));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i2 == iF) {
                        break;
                    }
                    i2++;
                }
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Override // defpackage.InterfaceC2611Zc1
    public final InterfaceC2877ad1 f(InterfaceC3145bd1 interfaceC3145bd1, List list, long j) {
        AbstractC4380gE1 abstractC4380gE1;
        AbstractC4380gE1 abstractC4380gE2;
        int i;
        int size = list.size();
        AbstractC4380gE1[] abstractC4380gE1Arr = new AbstractC4380gE1[size];
        int size2 = list.size();
        long j2 = 0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            abstractC4380gE1 = null;
            if (i3 >= size2) {
                break;
            }
            InterfaceC2299Wc1 interfaceC2299Wc1 = (InterfaceC2299Wc1) list.get(i3);
            Object objI = interfaceC2299Wc1.i();
            C5017id c5017id = objI instanceof C5017id ? (C5017id) objI : null;
            if (c5017id != null && ((Boolean) c5017id.b.getValue()).booleanValue()) {
                AbstractC4380gE1 abstractC4380gE1B = interfaceC2299Wc1.b(j);
                long jA = Mf3.a(abstractC4380gE1B.O, abstractC4380gE1B.P);
                abstractC4380gE1Arr[i3] = abstractC4380gE1B;
                j2 = jA;
            }
            i3++;
        }
        int size3 = list.size();
        for (int i4 = 0; i4 < size3; i4++) {
            InterfaceC2299Wc1 interfaceC2299Wc2 = (InterfaceC2299Wc1) list.get(i4);
            if (abstractC4380gE1Arr[i4] == null) {
                abstractC4380gE1Arr[i4] = interfaceC2299Wc2.b(j);
            }
        }
        if (interfaceC3145bd1.u()) {
            i = (int) (j2 >> 32);
        } else {
            if (size == 0) {
                abstractC4380gE2 = null;
            } else {
                abstractC4380gE2 = abstractC4380gE1Arr[0];
                int i5 = size - 1;
                if (i5 != 0) {
                    int i6 = abstractC4380gE2 != null ? abstractC4380gE2.O : 0;
                    YB0 it = new ZB0(1, i5, 1).iterator();
                    while (it.Q) {
                        AbstractC4380gE1 abstractC4380gE3 = abstractC4380gE1Arr[it.a()];
                        int i7 = abstractC4380gE3 != null ? abstractC4380gE3.O : 0;
                        if (i6 < i7) {
                            abstractC4380gE2 = abstractC4380gE3;
                            i6 = i7;
                        }
                    }
                }
            }
            i = abstractC4380gE2 != null ? abstractC4380gE2.O : 0;
        }
        if (interfaceC3145bd1.u()) {
            i2 = (int) (4294967295L & j2);
        } else {
            if (size != 0) {
                abstractC4380gE1 = abstractC4380gE1Arr[0];
                int i8 = size - 1;
                if (i8 != 0) {
                    int i9 = abstractC4380gE1 != null ? abstractC4380gE1.P : 0;
                    YB0 it2 = new ZB0(1, i8, 1).iterator();
                    while (it2.Q) {
                        AbstractC4380gE1 abstractC4380gE4 = abstractC4380gE1Arr[it2.a()];
                        int i10 = abstractC4380gE4 != null ? abstractC4380gE4.P : 0;
                        if (i9 < i10) {
                            abstractC4380gE1 = abstractC4380gE4;
                            i9 = i10;
                        }
                    }
                }
            }
            if (abstractC4380gE1 != null) {
                i2 = abstractC4380gE1.P;
            }
        }
        if (!interfaceC3145bd1.u()) {
            this.a.c.setValue(new C3568dC0(Mf3.a(i, i2)));
        }
        return interfaceC3145bd1.q(i, i2, R50.O, new C4213fd(abstractC4380gE1Arr, this, i, i2));
    }

    @Override // defpackage.InterfaceC2611Zc1
    public final int g(JC0 jc0, List list, int i) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(((InterfaceC2299Wc1) list.get(0)).a0(i));
            int iF = AbstractC6820pM.f(list);
            int i2 = 1;
            if (1 <= iF) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((InterfaceC2299Wc1) list.get(i2)).a0(i));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i2 == iF) {
                        break;
                    }
                    i2++;
                }
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Override // defpackage.InterfaceC2611Zc1
    public final int i(JC0 jc0, List list, int i) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(((InterfaceC2299Wc1) list.get(0)).X(i));
            int iF = AbstractC6820pM.f(list);
            int i2 = 1;
            if (1 <= iF) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((InterfaceC2299Wc1) list.get(i2)).X(i));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i2 == iF) {
                        break;
                    }
                    i2++;
                }
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }
}
