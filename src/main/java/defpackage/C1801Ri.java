package defpackage;

import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: Ri, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1801Ri implements InterfaceC2232Vl2 {
    public final List O;
    public final C5191jG2 P;
    public final C7398rW2 Q;
    public final InterfaceC0139Bi0 R;
    public final C5273jb S;
    public final C9126xy1 T;
    public boolean U = true;

    public C1801Ri(List list, Object obj, C5191jG2 c5191jG2, C7398rW2 c7398rW2, InterfaceC0139Bi0 interfaceC0139Bi0, C5273jb c5273jb) {
        this.O = list;
        this.P = c5191jG2;
        this.Q = c7398rW2;
        this.R = interfaceC0139Bi0;
        this.S = c5273jb;
        this.T = T03.h(obj, H53.Y);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0068 A[Catch: all -> 0x003b, TRY_ENTER, TryCatch #2 {all -> 0x003b, blocks: (B:13:0x0036, B:28:0x0068, B:30:0x0076, B:35:0x009b, B:37:0x00a9, B:40:0x00c3), top: B:55:0x0036 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0076 A[Catch: all -> 0x003b, TryCatch #2 {all -> 0x003b, blocks: (B:13:0x0036, B:28:0x0068, B:30:0x0076, B:35:0x009b, B:37:0x00a9, B:40:0x00c3), top: B:55:0x0036 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0092 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x0093  */
    /* JADX WARN: Code duplicated, block: B:35:0x009b A[Catch: all -> 0x003b, TRY_LEAVE, TryCatch #2 {all -> 0x003b, blocks: (B:13:0x0036, B:28:0x0068, B:30:0x0076, B:35:0x009b, B:37:0x00a9, B:40:0x00c3), top: B:55:0x0036 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00c3 A[Catch: all -> 0x003b, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x003b, blocks: (B:13:0x0036, B:28:0x0068, B:30:0x0076, B:35:0x009b, B:37:0x00a9, B:40:0x00c3), top: B:55:0x0036 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00d6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0074 -> B:44:0x00d8). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00d4 -> B:43:0x00d7). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object c(defpackage.InterfaceC4174fU r18) {
        /*
            Method dump skipped, instruction units count: 270
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C1801Ri.c(fU):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(C6586oU1 c6586oU1, InterfaceC4174fU interfaceC4174fU) {
        C1593Pi c1593Pi;
        if (interfaceC4174fU instanceof C1593Pi) {
            c1593Pi = (C1593Pi) interfaceC4174fU;
            int i = c1593Pi.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c1593Pi.U = i - Integer.MIN_VALUE;
            } else {
                c1593Pi = new C1593Pi(this, interfaceC4174fU);
            }
        } else {
            c1593Pi = new C1593Pi(this, interfaceC4174fU);
        }
        Object objQ = c1593Pi.S;
        XU xu = XU.O;
        int i2 = c1593Pi.U;
        Object obj = null;
        PU pu = c1593Pi.P;
        try {
            if (i2 == 0) {
                Gg3.i(objQ);
                C1697Qi c1697Qi = new C1697Qi(this, c6586oU1, null);
                c1593Pi.R = c6586oU1;
                c1593Pi.U = 1;
                objQ = AbstractC6885pb3.q(15000L, c1697Qi, c1593Pi);
                if (objQ == xu) {
                    return xu;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c6586oU1 = c1593Pi.R;
                Gg3.i(objQ);
            }
            obj = objQ;
            return obj;
        } catch (CancellationException e) {
            if (AbstractC7981tg3.l(pu)) {
                return obj;
            }
            throw e;
        } catch (Exception e2) {
            RU ru = (RU) pu.N(C0675Gm0.S);
            if (ru == null) {
                return obj;
            }
            ru.Q(pu, new IllegalStateException("Unable to load font " + c6586oU1, e2));
            return obj;
        }
    }

    @Override // defpackage.InterfaceC2232Vl2
    public final Object getValue() {
        return this.T.getValue();
    }
}
