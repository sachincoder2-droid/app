package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class MI {
    public static final List a = AbstractC6820pM.i(new CI("p01", "6k1/5ppp/8/8/8/8/5PPP/R5K1 w - - 0 1", "a1a8"), new CI("p02", "k7/7R/8/8/8/8/8/K5R1 w - - 0 1", "g1g8"), new CI("p03", "7k/R7/8/8/8/8/8/1R4K1 w - - 0 1", "b1b8"), new CI("p04", "4k3/8/4K3/8/8/8/8/R7 w - - 0 1", "a1a8"), new CI("p05", "7k/8/6K1/8/8/8/8/R7 w - - 0 1", "a1a8"), new CI("p06", "3k4/8/3K4/8/8/8/8/6Q1 w - - 0 1", "g1g8"), new CI("p07", "k7/8/1K6/8/8/8/8/6Q1 w - - 0 1", "g1g8"), new CI("p08", "6k1/5ppp/8/6Q1/8/8/8/6K1 w - - 0 1", "g5d8"), new CI("p09", "k7/pp6/8/8/8/8/8/K5Q1 w - - 0 1", "g1g8"), new CI("p10", "1k6/ppp5/8/8/8/8/8/K3R3 w - - 0 1", "e1e8"), new CI("p11", "6k1/5ppp/8/8/8/8/1Q3PPP/6K1 w - - 0 1", "b2b8"), new CI("p12", "5rk1/5pp1/8/7Q/8/3B4/8/6K1 w - - 0 1", "h5h7"), new CI("p13", "6k1/5p1p/5PpQ/8/8/8/8/6K1 w - - 0 1", "h6g7"), new CI("p14", "7k/R7/5N2/8/8/8/8/6K1 w - - 0 1", "a7h7"), new CI("p15", "6rk/6pp/8/6N1/8/8/8/6K1 w - - 0 1", "g5f7"), new CI("p16", "r1bqkbnr/pppp1ppp/2n5/4p3/2B1P3/5Q2/PPPP1PPP/RNB1K1NR w KQkq - 2 3", "f3f7"), new CI("p17", "k7/2P5/1K6/8/8/8/8/8 w - - 0 1", "c7c8q"), new CI("p18", "rnbqkbnr/pppp1ppp/8/4p3/6P1/5P2/PPPPP2P/RNBQKBNR b KQkq - 0 2", "d8h4"), new CI("p19", "2r3k1/8/8/8/8/8/5PPP/6K1 b - - 0 1", "c8c1"), new CI("p20", "6k1/8/8/8/8/5nq1/7P/7K b - - 0 1", "g3h2"), new CI("p21", "1r4k1/5ppp/8/8/8/8/5PPP/6K1 b - - 0 1", "b8b1"));
    public static final List b;

    static {
        BI bi = new BI("board", "grid", AbstractC6820pM.i(new DI("board.1", "4k3/8/8/8/8/8/8/4K3 w - - 0 1", new II(i("e4"))), new DI("board.2", "rnbqkbnr/pppppppp/8/8/8/8/PPPPPPPP/RNBQKBNR w KQkq - 0 1", new II(i("e1")))));
        BI bi2 = new BI("pawn", "pawn", AbstractC6820pM.i(new DI("pawn.1", "4k3/8/8/8/8/8/4P3/4K3 w - - 0 1", new GI(Collections.singleton("e2e4"))), new DI("pawn.2", "4k3/8/8/3p4/4P3/8/8/4K3 w - - 0 1", new GI(Collections.singleton("e4d5")))));
        BI bi3 = new BI("rook", "rook", AbstractC6820pM.i(new DI("rook.1", "4k3/8/8/8/3R4/8/8/4K3 w - - 0 1", new FI(i("d4"))), new DI("rook.2", "4k3/8/8/8/8/8/8/R3K3 w - - 0 1", new GI(Collections.singleton("a1a7")))));
        BI bi4 = new BI("bishop", "bishop", Collections.singletonList(new DI("bishop.1", "4k3/8/8/8/3B4/8/8/4K3 w - - 0 1", new FI(i("d4")))));
        BI bi5 = new BI("knight", "knight", AbstractC6820pM.i(new DI("knight.1", "4k3/8/8/8/3N4/8/8/4K3 w - - 0 1", new FI(i("d4"))), new DI("knight.2", "4k3/8/8/8/8/8/8/4K1N1 w - - 0 1", new GI(Collections.singleton("g1f3")))));
        BI bi6 = new BI("queen", "queen", Collections.singletonList(new DI("queen.1", "4k3/8/8/8/3Q4/8/8/4K3 w - - 0 1", new FI(i("d4")))));
        BI bi7 = new BI("king", "king", Collections.singletonList(new DI("king.1", "4k3/8/8/8/8/8/8/4K3 w - - 0 1", new FI(i("e1")))));
        BI bi8 = new BI("capture", "capture", Collections.singletonList(new DI("capture.1", "4k3/8/8/3b4/8/8/8/3RK3 w - - 0 1", new GI(Collections.singleton("d1d5")))));
        DI di = new DI("check.1", "4k3/8/8/8/8/8/8/R3K3 w - - 0 1", EI.b);
        EI ei = EI.c;
        b = AbstractC6820pM.i(bi, bi2, bi3, bi4, bi5, bi6, bi7, bi8, new BI("check", "check", AbstractC6820pM.i(di, new DI("check.2", "6k1/5ppp/8/8/8/8/8/R5K1 w - - 0 1", ei), new DI("check.3", "k7/8/1K6/8/8/8/8/2Q5 w - - 0 1", ei))), new BI("special", "castle", AbstractC6820pM.i(new DI("special.1", "4k3/8/8/8/8/8/8/4K2R w K - 0 1", new GI(Collections.singleton("e1g1"))), new DI("special.2", "4k3/8/8/3pP3/8/8/8/4K3 w - d6 0 1", new GI(Collections.singleton("e5d6"))), new DI("special.3", "4k3/1P6/8/8/8/8/8/4K3 w - - 0 1", new GI(Collections.singleton("b7b8q"))))), new BI("values", "values", Collections.singletonList(new DI("values.1", "4k3/8/3r1p2/8/4N3/8/8/4K3 w - - 0 1", new GI(Collections.singleton("e4d6"))))), new BI("opening", "opening", AbstractC6820pM.i(new DI("opening.1", "rnbqkbnr/pppppppp/8/8/8/8/PPPPPPPP/RNBQKBNR w KQkq - 0 1", new GI(B52.i("e2e4", "d2d4"))), new DI("opening.2", "rnbqkbnr/pppp1ppp/8/4p3/4P3/8/PPPP1PPP/RNBQKBNR w KQkq - 0 2", new GI(B52.i("g1f3", "b1c3"))), new DI("opening.3", "r1bqk2r/pppp1ppp/2n2n2/2b1p3/2B1P3/5N2/PPPP1PPP/RNBQK2R w KQkq - 4 4", new GI(Collections.singleton("e1g1"))))), new BI("tactics", "tactics", AbstractC6820pM.i(new DI("tactics.1", "r3k3/7p/8/1N6/8/8/P7/4K3 w - - 0 1", new GI(Collections.singleton("b5c7"))), new DI("tactics.2", "4k3/8/2n5/8/8/8/8/4KB2 w - - 0 1", new GI(Collections.singleton("f1b5"))), new DI("tactics.3", "7k/8/8/3p4/4Q3/8/8/4K3 w - - 0 1", new HI(i("e4"))))), new BI("mates", "mate", AbstractC6820pM.i(new DI("mates.1", "1k6/ppp5/8/8/8/8/8/K3R3 w - - 0 1", ei), new DI("mates.2", "3k4/8/3K4/8/8/8/8/6Q1 w - - 0 1", ei), new DI("mates.3", "7k/R7/8/8/8/8/8/1R4K1 w - - 0 1", ei))));
    }

    public static LI a(DI di, int i) {
        int[] iArr;
        OJ1 oj1A = AbstractC7163qd3.a(di.b);
        if (oj1A == null) {
            return new JI(1);
        }
        ArrayList arrayListG = oj1A.g();
        AbstractC9058xh3 abstractC9058xh3 = di.c;
        boolean z = abstractC9058xh3 instanceof II;
        if (z) {
            return new JI(9);
        }
        if (!arrayListG.contains(Integer.valueOf(i))) {
            return new JI(1);
        }
        boolean z2 = abstractC9058xh3 instanceof GI;
        KI ki = KI.a;
        if (z2) {
            GI gi = (GI) abstractC9058xh3;
            Set set = gi.b;
            ArrayList arrayList = new ArrayList(AbstractC7088qM.r(set, 10));
            Iterator it = set.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                iArr = oj1A.a;
                if (!zHasNext) {
                    break;
                }
                String strSubstring = ((String) it.next()).substring(0, 2);
                int i2 = -1;
                if (strSubstring.length() == 2) {
                    int lowerCase = Character.toLowerCase(strSubstring.charAt(0)) - 'a';
                    int iCharAt = strSubstring.charAt(1) - '1';
                    if (lowerCase >= 0 && lowerCase < 8 && iCharAt >= 0 && iCharAt < 8) {
                        i2 = (iCharAt * 8) + lowerCase;
                    }
                }
                arrayList.add(Integer.valueOf(iArr[i2]));
            }
            Set setT0 = AbstractC6552oM.t0(arrayList);
            if (gi.b.contains(AbstractC4346g63.e(i))) {
                return ki;
            }
            return !setT0.contains(Integer.valueOf(iArr[i & 63])) ? new JI(2) : new JI(3);
        }
        if (abstractC9058xh3 instanceof FI) {
            return (i & 63) == ((FI) abstractC9058xh3).b ? ki : new JI(2);
        }
        if (AbstractC2894ag3.b(abstractC9058xh3, EI.b)) {
            oj1A.h(i);
            boolean zE = oj1A.e();
            oj1A.m();
            return zE ? ki : new JI(4);
        }
        if (AbstractC2894ag3.b(abstractC9058xh3, EI.c)) {
            oj1A.h(i);
            boolean zIsEmpty = oj1A.g().isEmpty();
            boolean zE2 = oj1A.e();
            oj1A.m();
            if (zIsEmpty && zE2) {
                return ki;
            }
            return zIsEmpty ? new JI(6) : new JI(5);
        }
        if (!(abstractC9058xh3 instanceof HI)) {
            if (z) {
                return new JI(9);
            }
            throw new C6288nN();
        }
        if ((i & 63) != ((HI) abstractC9058xh3).b) {
            return new JI(2);
        }
        oj1A.h(i);
        boolean zA = oj1A.a((i >> 6) & 63, oj1A.b);
        oj1A.m();
        return zA ? new JI(7) : ki;
    }

    public static LI b(DI di, int i) {
        AbstractC9058xh3 abstractC9058xh3 = di.c;
        II ii = abstractC9058xh3 instanceof II ? (II) abstractC9058xh3 : null;
        if (ii == null) {
            return new JI(9);
        }
        return i == ii.b ? KI.a : new JI(8);
    }

    public static AI c(OJ1 oj1, int i) {
        int i2;
        int i3 = (i >> 15) & 3;
        int[] iArr = oj1.a;
        int i4 = 1;
        int i5 = i3 == 2 ? 1 : iArr[(i >> 6) & 63] & 7;
        if (i3 == 3) {
            if (((i >> 6) & 7) != 6) {
                i2 = 2;
            }
            int i6 = i & 63;
            return new AI(iArr[i6] & 7, i6, (i >> 6) & 63, i5, (i >> 12) & 7, i2, C7191qj1.A(oj1, i, oj1.g()), AbstractC4346g63.e(i));
        }
        i4 = 0;
        i2 = i4;
        int i7 = i & 63;
        return new AI(iArr[i7] & 7, i7, (i >> 6) & 63, i5, (i >> 12) & 7, i2, C7191qj1.A(oj1, i, oj1.g()), AbstractC4346g63.e(i));
    }

    public static DI d(Set set) {
        Object next;
        C5557ke0 c5557ke0 = new C5557ke0(new C5825le0(new C0554Fi(b, 1), DG.V, C3002b52.W));
        while (c5557ke0.a()) {
            next = c5557ke0.next();
            if (!set.contains(((DI) next).a)) {
                return (DI) next;
            }
        }
        next = null;
        return (DI) next;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0041  */
    /* JADX WARN: Code duplicated, block: B:17:0x0046  */
    public static int e(OJ1 oj1, C0340Dg1 c0340Dg1) {
        Integer numValueOf;
        C2921an c2921an = C2921an.l0;
        ArrayList arrayListG = oj1.g();
        OJ1 oj1B = oj1.b();
        Iterator it = arrayListG.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            oj1B.h(iIntValue);
            boolean z = oj1B.e() && oj1B.g().isEmpty();
            oj1B.m();
            if (z) {
                numValueOf = Integer.valueOf(iIntValue);
                return numValueOf != null ? numValueOf.intValue() : c0340Dg1.h(oj1, new C0236Cg1(5, 600L, 120000L), c2921an).a;
            }
        }
        numValueOf = null;
        if (numValueOf != null) {
        }
    }

    public static BI f(String str) {
        Object next;
        Iterator it = b.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (AbstractC2894ag3.b(((BI) next).a, str)) {
                return (BI) next;
            }
        }
        next = null;
        return (BI) next;
    }

    public static BI g(String str) {
        Object next;
        Iterator it = b.iterator();
        while (it.hasNext()) {
            next = it.next();
            List list = ((BI) next).c;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    if (AbstractC2894ag3.b(((DI) it2.next()).a, str)) {
                        return (BI) next;
                    }
                }
            }
        }
        next = null;
        return (BI) next;
    }

    public static DI h(String str) {
        int i;
        ArrayList arrayList = new ArrayList();
        Iterator it = b.iterator();
        while (it.hasNext()) {
            AbstractC8159uM.u(((BI) it.next()).c, arrayList);
        }
        Iterator it2 = arrayList.iterator();
        int i2 = 0;
        while (true) {
            if (!it2.hasNext()) {
                i2 = -1;
                break;
            }
            if (AbstractC2894ag3.b(((DI) it2.next()).a, str)) {
                break;
            }
            i2++;
        }
        if (i2 < 0 || (i = i2 + 1) >= arrayList.size()) {
            return null;
        }
        return (DI) arrayList.get(i);
    }

    public static int i(String str) {
        if (str.length() != 2) {
            return -1;
        }
        int lowerCase = Character.toLowerCase(str.charAt(0)) - 'a';
        int iCharAt = str.charAt(1) - '1';
        if (lowerCase < 0 || lowerCase >= 8 || iCharAt < 0 || iCharAt >= 8) {
            return -1;
        }
        return (iCharAt * 8) + lowerCase;
    }

    public static DI j(String str) {
        Object next;
        C5557ke0 c5557ke0 = new C5557ke0(new C5825le0(new C0554Fi(b, 1), DG.W, C3002b52.W));
        while (c5557ke0.a()) {
            next = c5557ke0.next();
            if (AbstractC2894ag3.b(((DI) next).a, str)) {
                return (DI) next;
            }
        }
        next = null;
        return (DI) next;
    }
}
