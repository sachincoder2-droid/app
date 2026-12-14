package defpackage;

import android.media.AudioRecord;
import android.os.SystemClock;
import java.io.File;
import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: el2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3986el2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public SD0 S;
    public Object T;
    public C5766lQ1 U;
    public int V;
    public /* synthetic */ Object W;
    public final /* synthetic */ C4522gl2 X;
    public final /* synthetic */ InterfaceC0035Ai0 Y;
    public final /* synthetic */ long Z;
    public final /* synthetic */ InterfaceC0555Fi0 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3986el2(C4522gl2 c4522gl2, InterfaceC0035Ai0 interfaceC0035Ai0, long j, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.X = c4522gl2;
        this.Y = interfaceC0035Ai0;
        this.Z = j;
        this.a0 = interfaceC0555Fi0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3986el2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C3986el2 c3986el2 = new C3986el2(this.X, this.Y, this.Z, this.a0, interfaceC4174fU);
        c3986el2.W = obj;
        return c3986el2;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01dc A[Catch: all -> 0x01df, TRY_LEAVE, TryCatch #21 {all -> 0x01df, blocks: (B:99:0x01d6, B:101:0x01dc), top: B:174:0x01d6 }] */
    /* JADX WARN: Code duplicated, block: B:104:0x01e5 A[Catch: all -> 0x01e8, TRY_LEAVE, TryCatch #5 {all -> 0x01e8, blocks: (B:102:0x01df, B:104:0x01e5), top: B:155:0x01df }] */
    /* JADX WARN: Code duplicated, block: B:133:0x024a A[Catch: all -> 0x024d, TRY_LEAVE, TryCatch #10 {all -> 0x024d, blocks: (B:131:0x0244, B:133:0x024a), top: B:163:0x0244 }] */
    /* JADX WARN: Code duplicated, block: B:136:0x0253 A[Catch: all -> 0x0256, TRY_LEAVE, TryCatch #18 {all -> 0x0256, blocks: (B:134:0x024d, B:136:0x0253), top: B:169:0x024d }] */
    /* JADX WARN: Code duplicated, block: B:82:0x01a3 A[Catch: Exception -> 0x004f, all -> 0x01c2, TRY_LEAVE, TryCatch #0 {Exception -> 0x004f, blocks: (B:17:0x0047, B:80:0x019a, B:82:0x01a3), top: B:149:0x0047 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x01b7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:85:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:92:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:94:0x01c8 A[Catch: Exception -> 0x002d, all -> 0x01bc, TryCatch #3 {Exception -> 0x002d, blocks: (B:8:0x0022, B:86:0x01b9, B:94:0x01c8, B:96:0x01cc), top: B:154:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x01cc A[Catch: Exception -> 0x002d, all -> 0x01bc, TRY_LEAVE, TryCatch #3 {Exception -> 0x002d, blocks: (B:8:0x0022, B:86:0x01b9, B:94:0x01c8, B:96:0x01cc), top: B:154:0x0022 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v16, types: [lQ1] */
    /* JADX WARN: Type inference failed for: r3v17, types: [lQ1] */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19, types: [lQ1] */
    /* JADX WARN: Type inference failed for: r3v2, types: [lQ1] */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v22, types: [lQ1] */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v2, types: [SD0] */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v5 */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws Throwable {
        CancellationException cancellationException;
        ?? r4;
        ?? r3;
        AudioRecord audioRecord;
        AudioRecord audioRecord2;
        WU wu;
        C5766lQ1 c5766lQ1;
        C2020Tk2 c2020Tk2;
        SD0 sd0;
        InterfaceC4414gN interfaceC4414gN;
        WU wu2;
        SD0 sd1;
        SD0 sd2;
        String str;
        Object objA;
        SD0 sd3;
        ?? r5;
        Object c2332Wk2;
        AudioRecord audioRecord3;
        AudioRecord audioRecord4;
        ?? r6;
        ?? r7 = "EARS open — transcriber ";
        Object obj2 = XU.O;
        int i = this.V;
        try {
            if (i == 0) {
                Gg3.i(obj);
                wu = (WU) this.W;
                this.X.i = this.Y;
                C4522gl2 c4522gl2 = this.X;
                this.W = wu;
                this.V = 1;
                c4522gl2.getClass();
                Object objH = AbstractC5030if3.h(AbstractC5651l00.b, new C4254fl2(c4522gl2, null), this);
                if (objH != obj2) {
                    objH = UG2.a;
                }
                if (objH == obj2) {
                    return obj2;
                }
            } else {
                if (i != 1) {
                    if (i == 2) {
                        r7 = this.U;
                        sd1 = (SD0) this.T;
                        interfaceC4414gN = (InterfaceC4414gN) this.S;
                        wu2 = (WU) this.W;
                        try {
                            try {
                                Gg3.i(obj);
                                r7 = r7;
                                try {
                                    if (((C5181jE0) interfaceC4414gN).h0()) {
                                        this.W = wu2;
                                        this.S = sd1;
                                        this.T = r7;
                                        this.U = null;
                                        this.V = 3;
                                        objA = ((C4682hN) interfaceC4414gN).A(this);
                                        if (objA == obj2) {
                                            return obj2;
                                        }
                                        sd3 = sd1;
                                        r6 = r7;
                                        str = (String) objA;
                                        r5 = r6;
                                        sd2 = sd3;
                                    } else {
                                        sd2 = sd1;
                                        str = null;
                                        r5 = r7;
                                    }
                                    if (str == null) {
                                        c2332Wk2 = C2436Xk2.a;
                                    } else {
                                        c2332Wk2 = new C2332Wk2(str);
                                    }
                                    sd2.g(null);
                                    audioRecord4 = (AudioRecord) r5.O;
                                    if (audioRecord4 != null) {
                                        audioRecord4.stop();
                                    }
                                    audioRecord3 = (AudioRecord) r5.O;
                                    if (audioRecord3 != null) {
                                        audioRecord3.release();
                                    }
                                    this.X.a();
                                    return c2332Wk2;
                                } catch (Throwable th) {
                                    th = th;
                                    obj2 = sd1;
                                    cancellationException = null;
                                    r3 = r7;
                                    r4 = obj2;
                                    r4.g(cancellationException);
                                    audioRecord2 = (AudioRecord) r3.O;
                                    if (audioRecord2 != null) {
                                        audioRecord2.stop();
                                    }
                                    audioRecord = (AudioRecord) r3.O;
                                    if (audioRecord != null) {
                                        audioRecord.release();
                                    }
                                    this.X.a();
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                sd0 = sd1;
                            }
                        } catch (Exception e) {
                            e = e;
                            sd0 = sd1;
                        }
                    } else {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        r7 = (C5766lQ1) this.T;
                        sd0 = this.S;
                        try {
                            try {
                                Gg3.i(obj);
                                objA = obj;
                                r6 = r7;
                                sd3 = sd0;
                                str = (String) objA;
                                r5 = r6;
                                sd2 = sd3;
                                if (str == null) {
                                    c2332Wk2 = C2436Xk2.a;
                                } else {
                                    c2332Wk2 = new C2332Wk2(str);
                                }
                                sd2.g(null);
                                try {
                                    audioRecord4 = (AudioRecord) r5.O;
                                    if (audioRecord4 != null) {
                                        audioRecord4.stop();
                                    }
                                } catch (Throwable unused) {
                                }
                                try {
                                    audioRecord3 = (AudioRecord) r5.O;
                                    if (audioRecord3 != null) {
                                        audioRecord3.release();
                                    }
                                } catch (Throwable unused2) {
                                }
                                this.X.a();
                                return c2332Wk2;
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } catch (Exception e2) {
                            e = e2;
                        }
                    }
                    cancellationException = null;
                    r3 = r7;
                    r4 = sd0;
                    r4.g(cancellationException);
                    try {
                        audioRecord2 = (AudioRecord) r3.O;
                        if (audioRecord2 != null) {
                            audioRecord2.stop();
                        }
                    } catch (Throwable unused3) {
                    }
                    try {
                        audioRecord = (AudioRecord) r3.O;
                        if (audioRecord != null) {
                            audioRecord.release();
                        }
                    } catch (Throwable unused4) {
                    }
                    this.X.a();
                    throw th;
                }
                wu = (WU) this.W;
                Gg3.i(obj);
            }
            String str2 = this.X.e;
            if (str2 != null) {
                return new C2540Yk2(str2);
            }
            C4682hN c4682hNA = Th3.a();
            C2020Tk2 c2020Tk2F = AbstractC5030if3.f(wu, null, 0, new C3719dl2(this.X, this.a0, c4682hNA, null), 3);
            C5766lQ1 c5766lQ2 = new C5766lQ1();
            try {
                int minBufferSize = AudioRecord.getMinBufferSize(16000, 16, 2);
                try {
                    if (minBufferSize <= 0) {
                        C2540Yk2 c2540Yk2 = new C2540Yk2("no recorder");
                        c2020Tk2F.g(null);
                        try {
                            AudioRecord audioRecord5 = (AudioRecord) c5766lQ2.O;
                            if (audioRecord5 != null) {
                                audioRecord5.stop();
                            }
                        } catch (Throwable unused5) {
                        }
                        try {
                            AudioRecord audioRecord6 = (AudioRecord) c5766lQ2.O;
                            if (audioRecord6 != null) {
                                audioRecord6.release();
                            }
                        } catch (Throwable unused6) {
                        }
                        this.X.a();
                        return c2540Yk2;
                    }
                    AudioRecord audioRecord7 = new AudioRecord(6, 16000, 16, 2, Math.max(minBufferSize, 8000));
                    if (audioRecord7.getState() != 1) {
                        C2540Yk2 c2540Yk3 = new C2540Yk2("recorder would not open");
                        c2020Tk2F.g(null);
                        try {
                            AudioRecord audioRecord8 = (AudioRecord) c5766lQ2.O;
                            if (audioRecord8 != null) {
                                audioRecord8.stop();
                            }
                        } catch (Throwable unused7) {
                        }
                        try {
                            AudioRecord audioRecord9 = (AudioRecord) c5766lQ2.O;
                            if (audioRecord9 != null) {
                                audioRecord9.release();
                            }
                        } catch (Throwable unused8) {
                        }
                        this.X.a();
                        return c2540Yk3;
                    }
                    c5766lQ2.O = audioRecord7;
                    audioRecord7.startRecording();
                    AbstractC1028Jw1.c(audioRecord7, "standby");
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    InterfaceC8130uE2 interfaceC8130uE2 = this.X.b;
                    boolean z = interfaceC8130uE2 != null && interfaceC8130uE2.a();
                    File file = AbstractC3806e6.a;
                    String str3 = z ? "ready" : "NOT ready yet";
                    AbstractC3806e6.c("EARS open — transcriber " + str3 + ", warmed " + (jElapsedRealtime - this.X.h) + " ms ago");
                    C5671l40 c5671l40 = new C5671l40(0);
                    byte[] bArr = new byte[3200];
                    long j = this.Z;
                    c5766lQ1 = c5766lQ2;
                    c2020Tk2 = c2020Tk2F;
                    try {
                        C3451cl2 c3451cl2 = new C3451cl2(c4682hNA, audioRecord7, bArr, this.X, c5671l40, jElapsedRealtime, null);
                        this.W = wu;
                        this.S = c4682hNA;
                        this.T = c2020Tk2;
                        this.U = c5766lQ1;
                        this.V = 2;
                        if (AbstractC6885pb3.q(j, c3451cl2, this) == obj2) {
                            return obj2;
                        }
                        r7 = c5766lQ1;
                        interfaceC4414gN = c4682hNA;
                        wu2 = wu;
                        sd1 = c2020Tk2;
                        if (((C5181jE0) interfaceC4414gN).h0()) {
                            this.W = wu2;
                            this.S = sd1;
                            this.T = r7;
                            this.U = null;
                            this.V = 3;
                            objA = ((C4682hN) interfaceC4414gN).A(this);
                            if (objA == obj2) {
                                return obj2;
                            }
                            sd3 = sd1;
                            r6 = r7;
                            str = (String) objA;
                            r5 = r6;
                            sd2 = sd3;
                        } else {
                            sd2 = sd1;
                            str = null;
                            r5 = r7;
                        }
                        if (str == null) {
                            c2332Wk2 = C2436Xk2.a;
                        } else {
                            c2332Wk2 = new C2332Wk2(str);
                        }
                        sd2.g(null);
                        audioRecord4 = (AudioRecord) r5.O;
                        if (audioRecord4 != null) {
                            audioRecord4.stop();
                        }
                        audioRecord3 = (AudioRecord) r5.O;
                        if (audioRecord3 != null) {
                            audioRecord3.release();
                        }
                        this.X.a();
                        return c2332Wk2;
                    } catch (Exception e3) {
                        e = e3;
                    } catch (Throwable th4) {
                        th = th4;
                        r7 = c5766lQ1;
                        obj2 = c2020Tk2;
                        cancellationException = null;
                        r3 = r7;
                        r4 = obj2;
                        r4.g(cancellationException);
                        audioRecord2 = (AudioRecord) r3.O;
                        if (audioRecord2 != null) {
                            audioRecord2.stop();
                        }
                        audioRecord = (AudioRecord) r3.O;
                        if (audioRecord != null) {
                            audioRecord.release();
                        }
                        this.X.a();
                        throw th;
                    }
                } catch (Exception e4) {
                    e = e4;
                    r7 = c5766lQ2;
                    sd0 = c2020Tk2F;
                } catch (Throwable th5) {
                    th = th5;
                    cancellationException = null;
                    r3 = c5766lQ2;
                    r4 = c2020Tk2F;
                }
            } catch (Exception e5) {
                e = e5;
                c5766lQ1 = c5766lQ2;
                c2020Tk2 = c2020Tk2F;
            } catch (Throwable th6) {
                th = th6;
                c5766lQ1 = c5766lQ2;
                c2020Tk2 = c2020Tk2F;
            }
            r7 = c5766lQ1;
            sd0 = c2020Tk2;
            if (!(e instanceof CancellationException)) {
                File file2 = AbstractC3806e6.a;
                AbstractC3806e6.c("EARS failed: " + e.getMessage());
            }
            String message = e.getMessage();
            if (message == null) {
                message = "failed";
            }
            C2540Yk2 c2540Yk4 = new C2540Yk2(message);
            sd0.g(null);
            try {
                AudioRecord audioRecord10 = (AudioRecord) r7.O;
                if (audioRecord10 != null) {
                    audioRecord10.stop();
                }
            } catch (Throwable unused9) {
            }
            try {
                AudioRecord audioRecord11 = (AudioRecord) r7.O;
                if (audioRecord11 != null) {
                    audioRecord11.release();
                }
            } catch (Throwable unused10) {
            }
            this.X.a();
            return c2540Yk4;
        } catch (Throwable th7) {
            th = th7;
        }
    }
}
