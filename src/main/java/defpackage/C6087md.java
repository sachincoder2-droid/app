package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: md, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6087md implements InterfaceC2611Zc1 {
    public final C7962td a;
    public boolean b;

    public C6087md(C7962td c7962td) {
        this.a = c7962td;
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
        Object obj;
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(((InterfaceC2299Wc1) list.get(i)).b(j));
        }
        Object obj2 = null;
        if (!arrayList.isEmpty()) {
            obj = arrayList.get(0);
            int i2 = ((AbstractC4380gE1) obj).O;
            int iF = AbstractC6820pM.f(arrayList);
            if (1 <= iF) {
                int i3 = 1;
                while (true) {
                    Object obj3 = arrayList.get(i3);
                    int i4 = ((AbstractC4380gE1) obj3).O;
                    if (i2 < i4) {
                        obj = obj3;
                        i2 = i4;
                    }
                    if (i3 == iF) {
                        break;
                    }
                    i3++;
                }
            }
        } else {
            obj = null;
        }
        AbstractC4380gE1 abstractC4380gE1 = (AbstractC4380gE1) obj;
        int i5 = abstractC4380gE1 != null ? abstractC4380gE1.O : 0;
        if (!arrayList.isEmpty()) {
            obj2 = arrayList.get(0);
            int i6 = ((AbstractC4380gE1) obj2).P;
            int iF2 = AbstractC6820pM.f(arrayList);
            if (1 <= iF2) {
                int i7 = 1;
                while (true) {
                    Object obj4 = arrayList.get(i7);
                    int i8 = ((AbstractC4380gE1) obj4).P;
                    if (i6 < i8) {
                        obj2 = obj4;
                        i6 = i8;
                    }
                    if (i7 == iF2) {
                        break;
                    }
                    i7++;
                }
            }
        }
        AbstractC4380gE1 abstractC4380gE2 = (AbstractC4380gE1) obj2;
        int i9 = abstractC4380gE2 != null ? abstractC4380gE2.P : 0;
        boolean zU = interfaceC3145bd1.u();
        C7962td c7962td = this.a;
        if (zU) {
            this.b = true;
            c7962td.a.setValue(new C3568dC0(Mf3.a(i5, i9)));
        } else if (!this.b) {
            c7962td.a.setValue(new C3568dC0(Mf3.a(i5, i9)));
        }
        return interfaceC3145bd1.q(i5, i9, R50.O, new C2393Xa(2, arrayList));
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
