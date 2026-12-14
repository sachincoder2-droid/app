package defpackage;

/* JADX INFO: renamed from: r6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7287r6 implements InterfaceC9576ze0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC9576ze0 P;

    public /* synthetic */ C7287r6(InterfaceC9576ze0 interfaceC9576ze0, int i) {
        this.O = i;
        this.P = interfaceC9576ze0;
    }

    /* JADX WARN: Code duplicated, block: B:112:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:136:0x022d  */
    /* JADX WARN: Code duplicated, block: B:156:0x027b  */
    /* JADX WARN: Code duplicated, block: B:180:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:200:0x0332  */
    /* JADX WARN: Code duplicated, block: B:217:0x037c  */
    /* JADX WARN: Code duplicated, block: B:236:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:253:0x0407  */
    /* JADX WARN: Code duplicated, block: B:26:0x0062  */
    /* JADX WARN: Code duplicated, block: B:270:0x045e  */
    /* JADX WARN: Code duplicated, block: B:287:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:308:0x04ec  */
    /* JADX WARN: Code duplicated, block: B:325:0x0530  */
    /* JADX WARN: Code duplicated, block: B:357:0x059e  */
    /* JADX WARN: Code duplicated, block: B:378:0x05e8  */
    /* JADX WARN: Code duplicated, block: B:399:0x0632  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:64:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:85:0x0147  */
    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    @Override // defpackage.InterfaceC9576ze0
    public final Object p(Object obj, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C7020q6 c7020q6;
        C8651wB c8651wB;
        KF kf;
        BW bw;
        C6434nv0 c6434nv0;
        IS0 is0;
        IZ0 iz0;
        JZ0 jz0;
        C6188n01 c6188n01;
        A71 a71;
        C3892eQ1 c3892eQ1;
        C5951m62 c5951m62;
        C6487o62 c6487o62;
        C6755p62 c6755p62;
        C7023q62 c7023q62;
        C7290r62 c7290r62;
        C7558s62 c7558s62;
        C0337Df2 c0337Df2;
        C2811aN2 c2811aN2;
        EX2 ex2;
        switch (this.O) {
            case 0:
                if (interfaceC4174fU instanceof C7020q6) {
                    c7020q6 = (C7020q6) interfaceC4174fU;
                    int i = c7020q6.S;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c7020q6.S = i - Integer.MIN_VALUE;
                    } else {
                        c7020q6 = new C7020q6(this, interfaceC4174fU);
                    }
                } else {
                    c7020q6 = new C7020q6(this, interfaceC4174fU);
                }
                Object obj2 = c7020q6.R;
                XU xu = XU.O;
                int i2 = c7020q6.S;
                if (i2 == 0) {
                    Gg3.i(obj2);
                    String str = ((C4205fb1) obj).a0;
                    c7020q6.S = 1;
                    if (this.P.p(str, c7020q6) == xu) {
                        return xu;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj2);
                }
                return UG2.a;
            case 1:
                if (interfaceC4174fU instanceof C8651wB) {
                    c8651wB = (C8651wB) interfaceC4174fU;
                    int i3 = c8651wB.S;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        c8651wB.S = i3 - Integer.MIN_VALUE;
                    } else {
                        c8651wB = new C8651wB(this, interfaceC4174fU);
                    }
                } else {
                    c8651wB = new C8651wB(this, interfaceC4174fU);
                }
                Object obj3 = c8651wB.R;
                XU xu2 = XU.O;
                int i4 = c8651wB.S;
                if (i4 == 0) {
                    Gg3.i(obj3);
                    XI1 xi1 = ((C5998mH1) obj).a;
                    String str2 = xi1 != null ? xi1.a : null;
                    c8651wB.S = 1;
                    if (this.P.p(str2, c8651wB) == xu2) {
                        return xu2;
                    }
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj3);
                }
                return UG2.a;
            case 2:
                if (interfaceC4174fU instanceof KF) {
                    kf = (KF) interfaceC4174fU;
                    int i5 = kf.S;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        kf.S = i5 - Integer.MIN_VALUE;
                    } else {
                        kf = new KF(this, interfaceC4174fU);
                    }
                } else {
                    kf = new KF(this, interfaceC4174fU);
                }
                Object obj4 = kf.R;
                XU xu3 = XU.O;
                int i6 = kf.S;
                if (i6 == 0) {
                    Gg3.i(obj4);
                    XI1 xi2 = ((C5998mH1) obj).a;
                    String str3 = xi2 != null ? xi2.a : null;
                    kf.S = 1;
                    if (this.P.p(str3, kf) == xu3) {
                        return xu3;
                    }
                } else {
                    if (i6 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj4);
                }
                return UG2.a;
            case 3:
                if (interfaceC4174fU instanceof BW) {
                    bw = (BW) interfaceC4174fU;
                    int i7 = bw.S;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        bw.S = i7 - Integer.MIN_VALUE;
                    } else {
                        bw = new BW(this, interfaceC4174fU);
                    }
                } else {
                    bw = new BW(this, interfaceC4174fU);
                }
                Object obj5 = bw.R;
                XU xu4 = XU.O;
                int i8 = bw.S;
                if (i8 == 0) {
                    Gg3.i(obj5);
                    AbstractC2128Ul2 abstractC2128Ul2 = (AbstractC2128Ul2) obj;
                    if (abstractC2128Ul2 instanceof VN1) {
                        throw ((VN1) abstractC2128Ul2).b;
                    }
                    if (!(abstractC2128Ul2 instanceof C4450gW)) {
                        if (abstractC2128Ul2 instanceof C9303yd0 ? true : abstractC2128Ul2 instanceof KG2) {
                            throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542".toString());
                        }
                        throw new C6288nN();
                    }
                    Object obj6 = ((C4450gW) abstractC2128Ul2).b;
                    bw.S = 1;
                    if (this.P.p(obj6, bw) == xu4) {
                        return xu4;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj5);
                }
                return UG2.a;
            case 4:
                if (interfaceC4174fU instanceof C6434nv0) {
                    c6434nv0 = (C6434nv0) interfaceC4174fU;
                    int i9 = c6434nv0.S;
                    if ((i9 & Integer.MIN_VALUE) != 0) {
                        c6434nv0.S = i9 - Integer.MIN_VALUE;
                    } else {
                        c6434nv0 = new C6434nv0(this, interfaceC4174fU);
                    }
                } else {
                    c6434nv0 = new C6434nv0(this, interfaceC4174fU);
                }
                Object obj7 = c6434nv0.R;
                XU xu5 = XU.O;
                int i10 = c6434nv0.S;
                if (i10 == 0) {
                    Gg3.i(obj7);
                    String str4 = ((C4205fb1) obj).a0;
                    c6434nv0.S = 1;
                    if (this.P.p(str4, c6434nv0) == xu5) {
                        return xu5;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj7);
                }
                return UG2.a;
            case 5:
                if (interfaceC4174fU instanceof IS0) {
                    is0 = (IS0) interfaceC4174fU;
                    int i11 = is0.S;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        is0.S = i11 - Integer.MIN_VALUE;
                    } else {
                        is0 = new IS0(this, interfaceC4174fU);
                    }
                } else {
                    is0 = new IS0(this, interfaceC4174fU);
                }
                Object obj8 = is0.R;
                XU xu6 = XU.O;
                int i12 = is0.S;
                if (i12 == 0) {
                    Gg3.i(obj8);
                    XI1 xi3 = ((C5998mH1) obj).a;
                    String str5 = xi3 != null ? xi3.a : null;
                    is0.S = 1;
                    if (this.P.p(str5, is0) == xu6) {
                        return xu6;
                    }
                } else {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj8);
                }
                return UG2.a;
            case 6:
                if (interfaceC4174fU instanceof IZ0) {
                    iz0 = (IZ0) interfaceC4174fU;
                    int i13 = iz0.S;
                    if ((i13 & Integer.MIN_VALUE) != 0) {
                        iz0.S = i13 - Integer.MIN_VALUE;
                    } else {
                        iz0 = new IZ0(this, interfaceC4174fU);
                    }
                } else {
                    iz0 = new IZ0(this, interfaceC4174fU);
                }
                Object obj9 = iz0.R;
                XU xu7 = XU.O;
                int i14 = iz0.S;
                if (i14 == 0) {
                    Gg3.i(obj9);
                    String str6 = ((C4205fb1) obj).U;
                    iz0.S = 1;
                    if (this.P.p(str6, iz0) == xu7) {
                        return xu7;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj9);
                }
                return UG2.a;
            case 7:
                if (interfaceC4174fU instanceof JZ0) {
                    jz0 = (JZ0) interfaceC4174fU;
                    int i15 = jz0.S;
                    if ((i15 & Integer.MIN_VALUE) != 0) {
                        jz0.S = i15 - Integer.MIN_VALUE;
                    } else {
                        jz0 = new JZ0(this, interfaceC4174fU);
                    }
                } else {
                    jz0 = new JZ0(this, interfaceC4174fU);
                }
                Object obj10 = jz0.R;
                XU xu8 = XU.O;
                int i16 = jz0.S;
                if (i16 == 0) {
                    Gg3.i(obj10);
                    C4205fb1 c4205fb1 = (C4205fb1) obj;
                    C3752du0 c3752du0G = Re3.g(c4205fb1.O, c4205fb1.P, new Integer(c4205fb1.Q), Boolean.valueOf(c4205fb1.R));
                    jz0.S = 1;
                    if (this.P.p(c3752du0G, jz0) == xu8) {
                        return xu8;
                    }
                } else {
                    if (i16 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj10);
                }
                return UG2.a;
            case 8:
                if (interfaceC4174fU instanceof C6188n01) {
                    c6188n01 = (C6188n01) interfaceC4174fU;
                    int i17 = c6188n01.S;
                    if ((i17 & Integer.MIN_VALUE) != 0) {
                        c6188n01.S = i17 - Integer.MIN_VALUE;
                    } else {
                        c6188n01 = new C6188n01(this, interfaceC4174fU);
                    }
                } else {
                    c6188n01 = new C6188n01(this, interfaceC4174fU);
                }
                Object obj11 = c6188n01.R;
                XU xu9 = XU.O;
                int i18 = c6188n01.S;
                if (i18 == 0) {
                    Gg3.i(obj11);
                    String str7 = ((C4205fb1) obj).n;
                    c6188n01.S = 1;
                    if (this.P.p(str7, c6188n01) == xu9) {
                        return xu9;
                    }
                } else {
                    if (i18 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj11);
                }
                return UG2.a;
            case 9:
                if (interfaceC4174fU instanceof A71) {
                    a71 = (A71) interfaceC4174fU;
                    int i19 = a71.S;
                    if ((i19 & Integer.MIN_VALUE) != 0) {
                        a71.S = i19 - Integer.MIN_VALUE;
                    } else {
                        a71 = new A71(this, interfaceC4174fU);
                    }
                } else {
                    a71 = new A71(this, interfaceC4174fU);
                }
                Object obj12 = a71.R;
                XU xu10 = XU.O;
                int i20 = a71.S;
                if (i20 == 0) {
                    Gg3.i(obj12);
                    if (((XM0) obj) == XM0.Q) {
                        a71.S = 1;
                        if (this.P.p(obj, a71) == xu10) {
                            return xu10;
                        }
                    }
                } else {
                    if (i20 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj12);
                }
                return UG2.a;
            case 10:
                if (interfaceC4174fU instanceof C3892eQ1) {
                    c3892eQ1 = (C3892eQ1) interfaceC4174fU;
                    int i21 = c3892eQ1.S;
                    if ((i21 & Integer.MIN_VALUE) != 0) {
                        c3892eQ1.S = i21 - Integer.MIN_VALUE;
                    } else {
                        c3892eQ1 = new C3892eQ1(this, interfaceC4174fU);
                    }
                } else {
                    c3892eQ1 = new C3892eQ1(this, interfaceC4174fU);
                }
                Object obj13 = c3892eQ1.R;
                XU xu11 = XU.O;
                int i22 = c3892eQ1.S;
                if (i22 == 0) {
                    Gg3.i(obj13);
                    Boolean boolValueOf = Boolean.valueOf(AbstractC4635hB0.m((EnumC5004ia1) obj));
                    c3892eQ1.S = 1;
                    if (this.P.p(boolValueOf, c3892eQ1) == xu11) {
                        return xu11;
                    }
                } else {
                    if (i22 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj13);
                }
                return UG2.a;
            case 11:
                if (interfaceC4174fU instanceof C5951m62) {
                    c5951m62 = (C5951m62) interfaceC4174fU;
                    int i23 = c5951m62.S;
                    if ((i23 & Integer.MIN_VALUE) != 0) {
                        c5951m62.S = i23 - Integer.MIN_VALUE;
                    } else {
                        c5951m62 = new C5951m62(this, interfaceC4174fU);
                    }
                } else {
                    c5951m62 = new C5951m62(this, interfaceC4174fU);
                }
                Object obj14 = c5951m62.R;
                XU xu12 = XU.O;
                int i24 = c5951m62.S;
                if (i24 == 0) {
                    Gg3.i(obj14);
                    String str8 = (String) ((C3179bk1) obj).c(S72.v0);
                    if (str8 == null) {
                        str8 = "91";
                    }
                    c5951m62.S = 1;
                    if (this.P.p(str8, c5951m62) == xu12) {
                        return xu12;
                    }
                } else {
                    if (i24 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj14);
                }
                return UG2.a;
            case 12:
                if (interfaceC4174fU instanceof C6487o62) {
                    c6487o62 = (C6487o62) interfaceC4174fU;
                    int i25 = c6487o62.S;
                    if ((i25 & Integer.MIN_VALUE) != 0) {
                        c6487o62.S = i25 - Integer.MIN_VALUE;
                    } else {
                        c6487o62 = new C6487o62(this, interfaceC4174fU);
                    }
                } else {
                    c6487o62 = new C6487o62(this, interfaceC4174fU);
                }
                Object obj15 = c6487o62.R;
                XU xu13 = XU.O;
                int i26 = c6487o62.S;
                if (i26 == 0) {
                    Gg3.i(obj15);
                    C3179bk1 c3179bk1 = (C3179bk1) obj;
                    String str9 = (String) c3179bk1.c(S72.F0);
                    if (str9 == null) {
                        str9 = "";
                    }
                    Long l = (Long) c3179bk1.c(S72.G0);
                    C5911ly1 c5911ly1 = new C5911ly1(str9, new Long(l != null ? l.longValue() : 0L));
                    c6487o62.S = 1;
                    if (this.P.p(c5911ly1, c6487o62) == xu13) {
                        return xu13;
                    }
                } else {
                    if (i26 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj15);
                }
                return UG2.a;
            case TYPE_UINT32_VALUE:
                if (interfaceC4174fU instanceof C6755p62) {
                    c6755p62 = (C6755p62) interfaceC4174fU;
                    int i27 = c6755p62.S;
                    if ((i27 & Integer.MIN_VALUE) != 0) {
                        c6755p62.S = i27 - Integer.MIN_VALUE;
                    } else {
                        c6755p62 = new C6755p62(this, interfaceC4174fU);
                    }
                } else {
                    c6755p62 = new C6755p62(this, interfaceC4174fU);
                }
                Object obj16 = c6755p62.R;
                XU xu14 = XU.O;
                int i28 = c6755p62.S;
                if (i28 == 0) {
                    Gg3.i(obj16);
                    String str10 = (String) ((C3179bk1) obj).c(S72.D0);
                    if (str10 == null) {
                        str10 = "";
                    }
                    c6755p62.S = 1;
                    if (this.P.p(str10, c6755p62) == xu14) {
                        return xu14;
                    }
                } else {
                    if (i28 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj16);
                }
                return UG2.a;
            case TYPE_ENUM_VALUE:
                if (interfaceC4174fU instanceof C7023q62) {
                    c7023q62 = (C7023q62) interfaceC4174fU;
                    int i29 = c7023q62.S;
                    if ((i29 & Integer.MIN_VALUE) != 0) {
                        c7023q62.S = i29 - Integer.MIN_VALUE;
                    } else {
                        c7023q62 = new C7023q62(this, interfaceC4174fU);
                    }
                } else {
                    c7023q62 = new C7023q62(this, interfaceC4174fU);
                }
                Object obj17 = c7023q62.R;
                XU xu15 = XU.O;
                int i30 = c7023q62.S;
                if (i30 == 0) {
                    Gg3.i(obj17);
                    C3179bk1 c3179bk2 = (C3179bk1) obj;
                    String str11 = (String) c3179bk2.c(S72.K0);
                    if (str11 == null) {
                        str11 = "";
                    }
                    Long l2 = (Long) c3179bk2.c(S72.L0);
                    C5911ly1 c5911ly2 = new C5911ly1(str11, new Long(l2 != null ? l2.longValue() : 0L));
                    c7023q62.S = 1;
                    if (this.P.p(c5911ly2, c7023q62) == xu15) {
                        return xu15;
                    }
                } else {
                    if (i30 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj17);
                }
                return UG2.a;
            case TYPE_SFIXED32_VALUE:
                if (interfaceC4174fU instanceof C7290r62) {
                    c7290r62 = (C7290r62) interfaceC4174fU;
                    int i31 = c7290r62.S;
                    if ((i31 & Integer.MIN_VALUE) != 0) {
                        c7290r62.S = i31 - Integer.MIN_VALUE;
                    } else {
                        c7290r62 = new C7290r62(this, interfaceC4174fU);
                    }
                } else {
                    c7290r62 = new C7290r62(this, interfaceC4174fU);
                }
                Object obj18 = c7290r62.R;
                XU xu16 = XU.O;
                int i32 = c7290r62.S;
                if (i32 == 0) {
                    Gg3.i(obj18);
                    C3179bk1 c3179bk3 = (C3179bk1) obj;
                    String str12 = (String) c3179bk3.c(S72.H0);
                    if (str12 == null) {
                        str12 = "";
                    }
                    Long l3 = (Long) c3179bk3.c(S72.I0);
                    Long l4 = new Long(l3 != null ? l3.longValue() : 0L);
                    Long l5 = (Long) c3179bk3.c(S72.J0);
                    C7866tF2 c7866tF2 = new C7866tF2(str12, l4, new Long(l5 != null ? l5.longValue() : 0L));
                    c7290r62.S = 1;
                    if (this.P.p(c7866tF2, c7290r62) == xu16) {
                        return xu16;
                    }
                } else {
                    if (i32 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj18);
                }
                return UG2.a;
            case 16:
                if (interfaceC4174fU instanceof C7558s62) {
                    c7558s62 = (C7558s62) interfaceC4174fU;
                    int i33 = c7558s62.S;
                    if ((i33 & Integer.MIN_VALUE) != 0) {
                        c7558s62.S = i33 - Integer.MIN_VALUE;
                    } else {
                        c7558s62 = new C7558s62(this, interfaceC4174fU);
                    }
                } else {
                    c7558s62 = new C7558s62(this, interfaceC4174fU);
                }
                Object obj19 = c7558s62.R;
                XU xu17 = XU.O;
                int i34 = c7558s62.S;
                if (i34 == 0) {
                    Gg3.i(obj19);
                    Integer num = (Integer) ((C3179bk1) obj).c(S72.p);
                    Integer num2 = new Integer(num != null ? num.intValue() : 0);
                    c7558s62.S = 1;
                    if (this.P.p(num2, c7558s62) == xu17) {
                        return xu17;
                    }
                } else {
                    if (i34 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj19);
                }
                return UG2.a;
            case TYPE_SINT32_VALUE:
                if (interfaceC4174fU instanceof C0337Df2) {
                    c0337Df2 = (C0337Df2) interfaceC4174fU;
                    int i35 = c0337Df2.S;
                    if ((i35 & Integer.MIN_VALUE) != 0) {
                        c0337Df2.S = i35 - Integer.MIN_VALUE;
                    } else {
                        c0337Df2 = new C0337Df2(this, interfaceC4174fU);
                    }
                } else {
                    c0337Df2 = new C0337Df2(this, interfaceC4174fU);
                }
                Object obj20 = c0337Df2.R;
                XU xu18 = XU.O;
                int i36 = c0337Df2.S;
                if (i36 == 0) {
                    Gg3.i(obj20);
                    XI1 xi4 = ((C5998mH1) obj).a;
                    String str13 = xi4 != null ? xi4.a : null;
                    c0337Df2.S = 1;
                    if (this.P.p(str13, c0337Df2) == xu18) {
                        return xu18;
                    }
                } else {
                    if (i36 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj20);
                }
                return UG2.a;
            case TYPE_SINT64_VALUE:
                if (interfaceC4174fU instanceof C2811aN2) {
                    c2811aN2 = (C2811aN2) interfaceC4174fU;
                    int i37 = c2811aN2.S;
                    if ((i37 & Integer.MIN_VALUE) != 0) {
                        c2811aN2.S = i37 - Integer.MIN_VALUE;
                    } else {
                        c2811aN2 = new C2811aN2(this, interfaceC4174fU);
                    }
                } else {
                    c2811aN2 = new C2811aN2(this, interfaceC4174fU);
                }
                Object obj21 = c2811aN2.R;
                XU xu19 = XU.O;
                int i38 = c2811aN2.S;
                if (i38 == 0) {
                    Gg3.i(obj21);
                    String str14 = ((C4205fb1) obj).a0;
                    c2811aN2.S = 1;
                    if (this.P.p(str14, c2811aN2) == xu19) {
                        return xu19;
                    }
                } else {
                    if (i38 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj21);
                }
                return UG2.a;
            default:
                if (interfaceC4174fU instanceof EX2) {
                    ex2 = (EX2) interfaceC4174fU;
                    int i39 = ex2.S;
                    if ((i39 & Integer.MIN_VALUE) != 0) {
                        ex2.S = i39 - Integer.MIN_VALUE;
                    } else {
                        ex2 = new EX2(this, interfaceC4174fU);
                    }
                } else {
                    ex2 = new EX2(this, interfaceC4174fU);
                }
                Object obj22 = ex2.R;
                XU xu20 = XU.O;
                int i40 = ex2.S;
                if (i40 == 0) {
                    Gg3.i(obj22);
                    Boolean boolValueOf2 = Boolean.valueOf(AbstractC4635hB0.m((EnumC5004ia1) obj));
                    ex2.S = 1;
                    if (this.P.p(boolValueOf2, ex2) == xu20) {
                        return xu20;
                    }
                } else {
                    if (i40 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj22);
                }
                return UG2.a;
        }
    }
}
