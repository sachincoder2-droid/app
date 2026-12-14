package defpackage;

import android.media.MediaPlayer;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class UC0 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ C5498kQ1 P;
    public final /* synthetic */ C7180qh0 Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ C7963td0 S;
    public final /* synthetic */ C4964iQ1 T;
    public final /* synthetic */ C4964iQ1 U;
    public final /* synthetic */ C6517oD0 V;
    public final /* synthetic */ C7856tD0 W;
    public final /* synthetic */ C1396Nk2 X;
    public final /* synthetic */ C8590vy1 Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;
    public final /* synthetic */ InterfaceC6123mk1 a0;
    public final /* synthetic */ InterfaceC6123mk1 b0;
    public final /* synthetic */ C8322uy1 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UC0(C5498kQ1 c5498kQ1, C7180qh0 c7180qh0, boolean z, C7963td0 c7963td0, C4964iQ1 c4964iQ1, C4964iQ1 c4964iQ2, C6517oD0 c6517oD0, C7856tD0 c7856tD0, C1396Nk2 c1396Nk2, C8590vy1 c8590vy1, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, C8322uy1 c8322uy1) {
        super(1);
        this.P = c5498kQ1;
        this.Q = c7180qh0;
        this.R = z;
        this.S = c7963td0;
        this.T = c4964iQ1;
        this.U = c4964iQ2;
        this.V = c6517oD0;
        this.W = c7856tD0;
        this.X = c1396Nk2;
        this.Y = c8590vy1;
        this.Z = interfaceC6123mk1;
        this.a0 = interfaceC6123mk2;
        this.b0 = interfaceC6123mk3;
        this.c0 = c8322uy1;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        float fC;
        float f;
        float fSin;
        float f2;
        long jLongValue = ((Number) obj).longValue();
        C5498kQ1 c5498kQ1 = this.P;
        long j = c5498kQ1.O;
        float fSin2 = 0.0f;
        boolean z = this.R;
        InterfaceC6123mk1 interfaceC6123mk1 = this.a0;
        C7180qh0 c7180qh0 = this.Q;
        C7963td0 c7963td0 = this.S;
        if (j >= 0 && !c7180qh0.d) {
            boolean z2 = AbstractC4911iD0.b(this.Z) || (AbstractC4911iD0.c(interfaceC6123mk1) && !z && c7963td0.a < 29.0f);
            long j2 = jLongValue - c5498kQ1.O;
            if (j2 >= (z2 ? 14000000L : 30000000L)) {
                float fH = AbstractC9316yf3.h(j2 / 1.0E9f, 0.0f, 0.25f);
                c5498kQ1.O = jLongValue;
                if (!c7180qh0.c) {
                    c7180qh0.a += fH;
                    if (AbstractC4911iD0.c(interfaceC6123mk1)) {
                        if (fH <= 0.0f) {
                            c7963td0.getClass();
                        } else {
                            c7963td0.a += fH;
                        }
                        C4964iQ1 c4964iQ1 = this.T;
                        c4964iQ1.O += fH;
                        C4964iQ1 c4964iQ2 = this.U;
                        c4964iQ2.O += fH;
                        if (c4964iQ1.O >= 0.2f) {
                            c4964iQ1.O = 0.0f;
                            C6517oD0 c6517oD0 = this.V;
                            MediaPlayer mediaPlayer = c6517oD0.g;
                            Float fValueOf = null;
                            if (mediaPlayer != null && c6517oD0.x) {
                                try {
                                    fValueOf = Float.valueOf(mediaPlayer.getCurrentPosition() / 1000.0f);
                                } catch (Exception unused) {
                                }
                            }
                            if (fValueOf == null) {
                                c7963td0.b = Float.NaN;
                            } else {
                                float fFloatValue = fValueOf.floatValue();
                                boolean z3 = Float.isNaN(c7963td0.b) || Math.abs(fFloatValue - c7963td0.b) > 5.0E-4f;
                                c7963td0.b = fFloatValue;
                                if (z3) {
                                    float f3 = c7963td0.a;
                                    float f4 = fFloatValue - f3;
                                    if (f4 > 0.25f) {
                                        c7963td0.a = fFloatValue;
                                    } else if (f4 >= -0.25f) {
                                        c7963td0.a = (f4 * 0.25f) + f3;
                                    } else if (c4964iQ2.O >= 1.5f) {
                                        c4964iQ2.O = 0.0f;
                                        MediaPlayer mediaPlayer2 = c6517oD0.g;
                                        if (mediaPlayer2 != null && c6517oD0.x && !c6517oD0.s) {
                                            try {
                                                mediaPlayer2.seekTo((long) (((Number) c6517oD0.b.a()).floatValue() * 1000.0f), 3);
                                            } catch (Exception e) {
                                                File file = AbstractC3806e6.a;
                                                AbstractC3806e6.c("INTRO sound resync_failed ".concat(e.getClass().getSimpleName()));
                                            }
                                        }
                                        c7963td0.b = Float.NaN;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return UG2.a;
        }
        c5498kQ1.O = jLongValue;
        c7180qh0.d = false;
        boolean zC = AbstractC4911iD0.c(interfaceC6123mk1);
        float f5 = c7963td0.a;
        float f6 = c7180qh0.a;
        C7856tD0 c7856tD0 = this.W;
        c7856tD0.b = 0.0f;
        c7856tD0.c = 1.0f;
        c7856tD0.d = 0.5f;
        c7856tD0.e = 0.0f;
        float[] fArr = c7856tD0.f;
        AbstractC0450Ei.w(fArr, 0.0f);
        float[] fArr2 = c7856tD0.g;
        AbstractC0450Ei.w(fArr2, 0.0f);
        c7856tD0.h = 0.0f;
        c7856tD0.i = 0.0f;
        c7856tD0.j = 1.0f;
        c7856tD0.k = 1.0f;
        c7856tD0.l = 0.0f;
        c7856tD0.m = 0.0f;
        c7856tD0.n = 0.0f;
        c7856tD0.o = 0.0f;
        c7856tD0.p = -1.0f;
        c7856tD0.q = 0.0f;
        c7856tD0.r = 0.0f;
        c7856tD0.s = 0.0f;
        c7856tD0.t = 0;
        float[] fArr3 = c7856tD0.u;
        AbstractC0450Ei.w(fArr3, 0.0f);
        c7856tD0.v = 0.0f;
        c7856tD0.w = 0;
        c7856tD0.x = 0.0f;
        c7856tD0.y = 0.0f;
        c7856tD0.z = 0.0f;
        c7856tD0.A = 1.0f;
        c7856tD0.B = -1.0f;
        c7856tD0.C = 0.0f;
        c7856tD0.a = z;
        if (!z) {
            fSin2 = (float) Math.sin((6.2831855f * f6) / 3.0f);
        }
        if (!zC) {
            c7856tD0.b = z ? 1.0f : AbstractC5838lg3.b(f6 / 0.8f);
            c7856tD0.c = (0.07f * fSin2) + 1.0f;
            c7856tD0.d = (fSin2 * 0.1f) + 0.45f;
        } else if (z) {
            c7856tD0.c = 2.6f;
            c7856tD0.d = 1.0f;
            c7856tD0.e = 1.0f;
            c7856tD0.z = 1.0f;
            c7856tD0.A = 1.0f;
            c7856tD0.B = -1.0f;
            c7856tD0.w = 4;
            c7856tD0.x = 1.0f;
            c7856tD0.y = 1.0f;
            c7856tD0.C = 1.0f;
        } else {
            c7856tD0.b = 1.0f - AbstractC5838lg3.b(f5 / 0.5f);
            float fC2 = AbstractC5838lg3.c(AbstractC5838lg3.b(f5 / 1.5f));
            c7856tD0.c = (fC2 * 0.7f) + 1.0f;
            c7856tD0.d = (fC2 * 0.5f) + 0.5f;
            fArr[0] = fC2;
            c7856tD0.i = 1.0f;
            c7856tD0.h = 1.0f;
            int i = 1;
            while (i < 6) {
                float f7 = f5 - G9.a[i - 1];
                if (f7 >= 0.0f) {
                    fArr[i] = AbstractC5838lg3.b(f7 / 0.15f);
                    fArr2[i] = (float) Math.exp((-f7) / 0.35f);
                }
                i++;
                fSin2 = fSin2;
            }
            float f8 = fSin2;
            c7856tD0.m = AbstractC5838lg3.b((f5 - 6.6f) / 0.6f);
            if (f5 <= 6.6f) {
                fC = 0.0f;
            } else {
                float fMin = (Math.min(f5, 9.8f) - 6.6f) * 0.9f;
                if (f5 > 9.8f) {
                    float fMin2 = Math.min(f5, 12.0f) - 9.8f;
                    fMin = (((0.9545455f * fMin2) * fMin2) / 2.0f) + (0.9f * fMin2) + fMin;
                }
                fC = f5 > 12.0f ? AbstractC6494o8.c(f5, 12.0f, 1.2f, fMin) : fMin;
            }
            c7856tD0.n = fC;
            c7856tD0.o = AbstractC5838lg3.b((f5 - 7.3f) / 2.0f);
            if (f5 >= 9.8f && f5 < 12.0f) {
                float f9 = (f5 - 9.8f) / 2.1999998f;
                float fB = AbstractC5838lg3.b(f9);
                c7856tD0.j = 1.0f - (((3.0f - (fB * 2.0f)) * (fB * fB)) * 0.089999974f);
                c7856tD0.k = (f9 * 0.6f) + 1.0f;
                c7856tD0.c = (f9 * 0.25f) + c7856tD0.c;
                c7856tD0.d = (f9 * 0.3f) + c7856tD0.d;
            }
            if (f5 >= 12.0f) {
                float f10 = f5 - 12.0f;
                if (f10 <= 0.0f) {
                    fSin = 0.91f;
                } else {
                    double d = 5.7119865f * f10;
                    fSin = (((((float) Math.sin(d)) * 0.2f) - (((float) Math.cos(d)) * 0.089999974f)) * ((float) Math.exp((-f10) / 0.45f))) + 1.0f;
                }
                c7856tD0.j = fSin;
                c7856tD0.k = ((float) Math.exp((-f10) / 0.4f)) + 1.0f;
                if (0.0f > f10 || f10 > 0.25f) {
                    f2 = 0.0f;
                } else {
                    float f11 = 1.0f - (f10 / 0.25f);
                    f2 = f11 * f11 * 0.85f;
                }
                c7856tD0.q = f2;
                if (f10 < 0.2f) {
                    float f12 = 1.0f - (f10 / 0.2f);
                    float f13 = f12 * f12 * 6.0f;
                    c7856tD0.r = ((float) Math.sin(144.51326f * f10)) * f13;
                    c7856tD0.s = f13 * 0.7f * ((float) Math.sin((106.814156f * f10) + 1.1f));
                }
                if (f10 <= 0.7f) {
                    c7856tD0.p = f10 / 0.7f;
                }
            } else {
                fArr3 = fArr3;
            }
            if (f5 < 23.5f) {
                int i2 = 0;
                for (int i3 = 0; i3 < 7; i3++) {
                    float f14 = f5 - G9.b[i3];
                    if (f14 >= 0.0f) {
                        i2++;
                        fArr3[i3] = AbstractC5838lg3.b(f14 / 0.6f);
                    }
                }
                c7856tD0.t = i2;
                c7856tD0.v = i2 > 0 ? 1.0f : 0.0f;
            }
            if (f5 >= 19.6f) {
                float fC3 = 1.0f - (AbstractC5838lg3.c(AbstractC5838lg3.b((f5 - 19.6f) / 0.3f)) * 0.8f);
                c7856tD0.i *= fC3;
                c7856tD0.v *= fC3;
                c7856tD0.m *= fC3;
            }
            if (f5 >= 22.0f && f5 < 23.5f) {
                float fB2 = AbstractC5838lg3.b((f5 - 22.0f) / 1.5f);
                c7856tD0.l = fB2 * fB2;
                float f15 = (0.45f * fB2) + 0.2f;
                c7856tD0.i = f15;
                c7856tD0.v = f15;
                c7856tD0.h = 1.0f - AbstractC5838lg3.b(fB2 * 2.0f);
                c7856tD0.m = 0.0f;
                c7856tD0.c = (fB2 * 0.35f) + c7856tD0.c;
                c7856tD0.d = (fB2 * 0.4f) + c7856tD0.d;
            }
            if (f5 >= 23.5f) {
                float f16 = f5 - 23.5f;
                if (0.0f > f16 || f16 > 0.25f) {
                    f = 0.0f;
                } else {
                    float f17 = 1.0f - (f16 / 0.25f);
                    f = f17 * f17 * 0.85f;
                }
                c7856tD0.q = f;
                float fC4 = AbstractC5838lg3.c(AbstractC5838lg3.b(f16 / 0.7f));
                c7856tD0.e = fC4;
                c7856tD0.c = (1.2f * fC4) + 1.7f;
                c7856tD0.d = (fC4 * 0.2f) + 1.0f;
                c7856tD0.t = 0;
                c7856tD0.v = 0.0f;
                c7856tD0.l = 0.0f;
                float fC5 = AbstractC5838lg3.c(AbstractC5838lg3.b(f16 / 2.5f));
                c7856tD0.j = (0.65f * fC5) + 0.35f;
                c7856tD0.k = 1.0f;
                c7856tD0.i = 0.24f * fC5;
                c7856tD0.h = 0.7f;
                c7856tD0.m = fC5 * 0.6f;
                c7856tD0.p = -1.0f;
                float fC6 = AbstractC5838lg3.c(AbstractC5838lg3.b((f5 - 23.6f) / 0.7f));
                c7856tD0.z = fC6;
                c7856tD0.A = 1.06f - (fC6 * 0.06f);
                float f18 = (f5 - 24.0f) / 1.3f;
                c7856tD0.B = (0.0f > f18 || f18 > 1.0f) ? -1.0f : f18;
                c7856tD0.C = AbstractC5838lg3.c(AbstractC5838lg3.b((f5 - 28.0f) / 0.6f));
            }
            c7856tD0.c = AbstractC6494o8.r(f8, 0.07f, 1.0f, c7856tD0.c);
            if (f5 >= 24.8f) {
                AbstractC5838lg3.d(c7856tD0, 4, f5, 24.8f, Float.POSITIVE_INFINITY, 1.2f);
            } else if (f5 >= 19.9f && f5 < 22.0f) {
                AbstractC5838lg3.d(c7856tD0, 3, f5, 19.9f, 22.0f, 0.0f);
            } else if (f5 >= 6.8f && f5 < 9.8f) {
                AbstractC5838lg3.d(c7856tD0, 2, f5, 6.8f, 9.8f, 0.0f);
            } else if (f5 >= 1.5f && f5 < 4.0f) {
                AbstractC5838lg3.d(c7856tD0, 1, f5, 1.5f, 4.0f, 0.0f);
            }
        }
        C1396Nk2 c1396Nk2 = this.X;
        if (c1396Nk2 != null) {
            c1396Nk2.b = ((Boolean) interfaceC6123mk1.getValue()).booleanValue() ? 1.0f : 0.32f;
        }
        if (c7856tD0.C > 0.0f) {
            InterfaceC6123mk1 interfaceC6123mk2 = this.b0;
            if (!((Boolean) interfaceC6123mk2.getValue()).booleanValue()) {
                interfaceC6123mk2.setValue(Boolean.TRUE);
            }
        }
        int i4 = c7856tD0.w;
        C8322uy1 c8322uy1 = this.c0;
        if (i4 != c8322uy1.h()) {
            c8322uy1.i(c7856tD0.w);
        }
        this.Y.i(jLongValue);
        return UG2.a;
    }
}
