package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: renamed from: Rc2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1780Rc2 extends MU1 implements InterfaceC0555Fi0 {
    public Object Q;
    public Iterator R;
    public int S;
    public int T;
    public /* synthetic */ Object U;
    public final /* synthetic */ int V;
    public final /* synthetic */ int W;
    public final /* synthetic */ Iterator X;
    public final /* synthetic */ boolean Y = false;
    public final /* synthetic */ boolean Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1780Rc2(int i, int i2, Iterator it, boolean z, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.V = i;
        this.W = i2;
        this.X = it;
        this.Z = z;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1780Rc2) r((InterfaceC4174fU) obj2, (Y42) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C1780Rc2 c1780Rc2 = new C1780Rc2(this.V, this.W, this.X, this.Z, interfaceC4174fU);
        c1780Rc2.U = obj;
        return c1780Rc2;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x008d  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:51:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:53:0x0101  */
    /* JADX WARN: Code duplicated, block: B:56:0x0106  */
    /* JADX WARN: Code duplicated, block: B:57:0x010b  */
    /* JADX WARN: Code duplicated, block: B:61:0x011e  */
    /* JADX WARN: Code duplicated, block: B:62:0x0120  */
    /* JADX WARN: Code duplicated, block: B:68:0x013b  */
    /* JADX WARN: Code duplicated, block: B:71:0x0141 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x0143  */
    /* JADX WARN: Code duplicated, block: B:73:0x0145  */
    /* JADX WARN: Code duplicated, block: B:76:0x0158  */
    /* JADX WARN: Code duplicated, block: B:78:0x0160  */
    /* JADX WARN: Code duplicated, block: B:83:0x0131 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x011c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x0119 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x0096 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x009f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x0093 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x0087 A[SYNTHETIC] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        int i;
        C7126qV1 c7126qV1;
        Y42 y42;
        Iterator it;
        ArrayList arrayList;
        Y42 y43;
        int i2;
        Iterator it2;
        Object next;
        C7126qV1 c7126qV2;
        Y42 y44;
        Object next2;
        int iD;
        int i3;
        Object[] objArr;
        Object arrayList2;
        int i4;
        Object[] array;
        Object arrayList3;
        XU xu = XU.O;
        int i5 = this.T;
        boolean z = this.Z;
        boolean z2 = this.Y;
        int i6 = this.W;
        int i7 = this.V;
        if (i5 == 0) {
            Gg3.i(obj);
            Y42 y45 = (Y42) this.U;
            int i8 = i7 <= 1024 ? i7 : 1024;
            i = i6 - i7;
            Iterator it3 = this.X;
            if (i >= 0) {
                arrayList = new ArrayList(i8);
                y43 = y45;
                i2 = 0;
                it2 = it3;
                while (it2.hasNext()) {
                    next = it2.next();
                    if (i2 > 0) {
                        i2--;
                    } else {
                        arrayList.add(next);
                        if (arrayList.size() == i7) {
                            this.U = y43;
                            this.Q = arrayList;
                            this.R = it2;
                            this.S = i;
                            this.T = 1;
                            y43.b(this, arrayList);
                            return xu;
                        }
                    }
                }
                if (!arrayList.isEmpty()) {
                    this.U = null;
                    this.Q = null;
                    this.R = null;
                    this.T = 2;
                    y43.b(this, arrayList);
                    return xu;
                }
            } else {
                c7126qV1 = new C7126qV1(new Object[i8], 0);
                y42 = y45;
                it = it3;
                while (it.hasNext()) {
                    next2 = it.next();
                    iD = c7126qV1.d();
                    i3 = c7126qV1.P;
                    if (iD != i3) {
                        throw new IllegalStateException("ring buffer is full");
                    }
                    int i9 = c7126qV1.Q;
                    int i10 = c7126qV1.R;
                    objArr = c7126qV1.O;
                    objArr[(i9 + i10) % i3] = next2;
                    c7126qV1.R = i10 + 1;
                    if (c7126qV1.d() != i3) {
                        if (c7126qV1.R < i7) {
                            if (z2) {
                                arrayList2 = c7126qV1;
                            } else {
                                arrayList2 = new ArrayList(c7126qV1);
                            }
                            this.U = y42;
                            this.Q = c7126qV1;
                            this.R = it;
                            this.T = 3;
                            y42.b(this, arrayList2);
                            return xu;
                        }
                        i4 = i3 + (i3 >> 1) + 1;
                        if (i4 > i7) {
                            i4 = i7;
                        }
                        if (c7126qV1.Q == 0) {
                            array = Arrays.copyOf(objArr, i4);
                        } else {
                            array = c7126qV1.toArray(new Object[i4]);
                        }
                        c7126qV1 = new C7126qV1(array, c7126qV1.R);
                    }
                }
                if (z) {
                    c7126qV2 = c7126qV1;
                    y44 = y42;
                    if (c7126qV2.R > i6) {
                        if (z2) {
                            arrayList3 = c7126qV2;
                        } else {
                            arrayList3 = new ArrayList(c7126qV2);
                        }
                        this.U = y44;
                        this.Q = c7126qV2;
                        this.R = null;
                        this.T = 4;
                        y44.b(this, arrayList3);
                        return xu;
                    }
                    if (true ^ c7126qV2.isEmpty()) {
                        this.U = null;
                        this.Q = null;
                        this.R = null;
                        this.T = 5;
                        y44.b(this, c7126qV2);
                        return xu;
                    }
                }
            }
        } else if (i5 != 1) {
            if (i5 != 2) {
                if (i5 == 3) {
                    it = this.R;
                    c7126qV1 = (C7126qV1) this.Q;
                    y42 = (Y42) this.U;
                    Gg3.i(obj);
                    c7126qV1.e(i6);
                    while (it.hasNext()) {
                        next2 = it.next();
                        iD = c7126qV1.d();
                        i3 = c7126qV1.P;
                        if (iD != i3) {
                            throw new IllegalStateException("ring buffer is full");
                        }
                        int i11 = c7126qV1.Q;
                        int i12 = c7126qV1.R;
                        objArr = c7126qV1.O;
                        objArr[(i11 + i12) % i3] = next2;
                        c7126qV1.R = i12 + 1;
                        if (c7126qV1.d() != i3) {
                            if (c7126qV1.R < i7) {
                                if (z2) {
                                    arrayList2 = c7126qV1;
                                } else {
                                    arrayList2 = new ArrayList(c7126qV1);
                                }
                                this.U = y42;
                                this.Q = c7126qV1;
                                this.R = it;
                                this.T = 3;
                                y42.b(this, arrayList2);
                                return xu;
                            }
                            i4 = i3 + (i3 >> 1) + 1;
                            if (i4 > i7) {
                                i4 = i7;
                            }
                            if (c7126qV1.Q == 0) {
                                array = Arrays.copyOf(objArr, i4);
                            } else {
                                array = c7126qV1.toArray(new Object[i4]);
                            }
                            c7126qV1 = new C7126qV1(array, c7126qV1.R);
                        }
                    }
                    if (z) {
                        c7126qV2 = c7126qV1;
                        y44 = y42;
                    }
                } else if (i5 == 4) {
                    c7126qV2 = (C7126qV1) this.Q;
                    y44 = (Y42) this.U;
                    Gg3.i(obj);
                    c7126qV2.e(i6);
                } else if (i5 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                if (c7126qV2.R > i6) {
                    if (z2) {
                        arrayList3 = c7126qV2;
                    } else {
                        arrayList3 = new ArrayList(c7126qV2);
                    }
                    this.U = y44;
                    this.Q = c7126qV2;
                    this.R = null;
                    this.T = 4;
                    y44.b(this, arrayList3);
                    return xu;
                }
                if (true ^ c7126qV2.isEmpty()) {
                    this.U = null;
                    this.Q = null;
                    this.R = null;
                    this.T = 5;
                    y44.b(this, c7126qV2);
                    return xu;
                }
            }
            Gg3.i(obj);
        } else {
            i2 = this.S;
            it2 = this.R;
            arrayList = (ArrayList) this.Q;
            y43 = (Y42) this.U;
            Gg3.i(obj);
            if (z2) {
                arrayList.clear();
            } else {
                arrayList = new ArrayList(i7);
            }
            i = i2;
            while (it2.hasNext()) {
                next = it2.next();
                if (i2 > 0) {
                    i2--;
                } else {
                    arrayList.add(next);
                    if (arrayList.size() == i7) {
                        this.U = y43;
                        this.Q = arrayList;
                        this.R = it2;
                        this.S = i;
                        this.T = 1;
                        y43.b(this, arrayList);
                        return xu;
                    }
                }
            }
            if ((!arrayList.isEmpty()) && (z || arrayList.size() == i7)) {
                this.U = null;
                this.Q = null;
                this.R = null;
                this.T = 2;
                y43.b(this, arrayList);
                return xu;
            }
        }
        return UG2.a;
    }
}
