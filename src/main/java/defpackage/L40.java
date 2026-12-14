package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class L40 {
    public static final RF2 a;
    public static final RF2 b;
    public static final RF2 c;

    static {
        CV cv = new CV(0.4f, 0.0f, 0.6f, 1.0f);
        a = new RF2(120, AbstractC6207n40.a, 2);
        b = new RF2(150, cv, 2);
        c = new RF2(120, cv, 2);
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0009 A[PHI: r1
  0x0009: PHI (r1v2 RF2) = (r1v0 RF2), (r1v0 RF2), (r1v0 RF2), (r1v3 RF2), (r1v3 RF2), (r1v3 RF2), (r1v3 RF2) binds: [B:19:0x0022, B:22:0x0027, B:28:0x0033, B:5:0x0007, B:8:0x000d, B:11:0x0012, B:14:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    public static final Object a(C2505Yc c2505Yc, float f, InterfaceC5173jC0 interfaceC5173jC0, InterfaceC5173jC0 interfaceC5173jC1, InterfaceC4174fU interfaceC4174fU) {
        RF2 rf2;
        RF2 rf3 = null;
        if (interfaceC5173jC1 != null) {
            boolean z = interfaceC5173jC1 instanceof BK1;
            rf2 = a;
            if (z || (interfaceC5173jC1 instanceof J20) || (interfaceC5173jC1 instanceof C7493rs0) || (interfaceC5173jC1 instanceof C7170qf0)) {
                rf3 = rf2;
            }
        } else if (interfaceC5173jC0 != null) {
            boolean z2 = interfaceC5173jC0 instanceof BK1;
            rf2 = b;
            if (z2 || (interfaceC5173jC0 instanceof J20)) {
                rf3 = rf2;
            } else if (interfaceC5173jC0 instanceof C7493rs0) {
                rf3 = c;
            } else if (interfaceC5173jC0 instanceof C7170qf0) {
                rf3 = rf2;
            }
        }
        RF2 rf4 = rf3;
        UG2 ug2 = UG2.a;
        XU xu = XU.O;
        if (rf4 != null) {
            Object objC = C2505Yc.c(c2505Yc, new K10(f), rf4, null, interfaceC4174fU, 12);
            return objC == xu ? objC : ug2;
        }
        Object objE = c2505Yc.e(interfaceC4174fU, new K10(f));
        return objE == xu ? objE : ug2;
    }
}
