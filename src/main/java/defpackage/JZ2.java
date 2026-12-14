package defpackage;

import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;

/* JADX INFO: loaded from: classes.dex */
public final class JZ2 implements InterfaceC3533d43 {
    public final /* synthetic */ int a;
    public static final JZ2 b = new JZ2(0);
    public static final JZ2 c = new JZ2(1);
    public static final JZ2 d = new JZ2(2);
    public static final JZ2 e = new JZ2(3);
    public static final JZ2 f = new JZ2(4);
    public static final JZ2 g = new JZ2(5);
    public static final JZ2 h = new JZ2(6);
    public static final JZ2 i = new JZ2(7);
    public static final JZ2 j = new JZ2(8);
    public static final JZ2 k = new JZ2(9);
    public static final JZ2 l = new JZ2(10);
    public static final JZ2 m = new JZ2(11);
    public static final JZ2 n = new JZ2(12);
    public static final JZ2 o = new JZ2(13);
    public static final JZ2 p = new JZ2(14);
    public static final JZ2 q = new JZ2(15);
    public static final JZ2 r = new JZ2(16);
    public static final JZ2 s = new JZ2(17);
    public static final JZ2 t = new JZ2(18);
    public static final JZ2 u = new JZ2(19);
    public static final JZ2 v = new JZ2(20);
    public static final JZ2 w = new JZ2(21);
    public static final JZ2 x = new JZ2(22);
    public static final JZ2 y = new JZ2(23);
    public static final JZ2 z = new JZ2(24);
    public static final JZ2 A = new JZ2(25);
    public static final JZ2 B = new JZ2(26);
    public static final JZ2 C = new JZ2(27);

    public /* synthetic */ JZ2(int i2) {
        this.a = i2;
    }

    /* JADX WARN: Code duplicated, block: B:758:0x0b9d  */
    private final boolean b(int i2) {
        Qf3 qf3;
        Qf3 qf4 = Qf3.PROVIDER_ANY;
        if (i2 != 0 && i2 != 0) {
            switch (i2) {
                case 0:
                    qf3 = Qf3.PROVIDER_ANY;
                    break;
                case 4416:
                    qf3 = Qf3.PROVIDER_CENTRAL_EUROPEAN_DATA_AGENCY;
                    break;
                case 4417:
                    qf3 = Qf3.PROVIDER_ANASAT;
                    break;
                case 4418:
                    qf3 = Qf3.PROVIDER_MINED_POSTCODES;
                    break;
                case 4419:
                    qf3 = Qf3.PROVIDER_DMAPAS;
                    break;
                case 4420:
                    qf3 = Qf3.PROVIDER_COMMON_LOCALE_DATA_REPOSITORY;
                    break;
                case 4421:
                    qf3 = Qf3.PROVIDER_CH_SBB;
                    break;
                case 4422:
                    qf3 = Qf3.PROVIDER_SKENERGY;
                    break;
                case 4423:
                    qf3 = Qf3.PROVIDER_GBRMPA;
                    break;
                case 4424:
                    qf3 = Qf3.PROVIDER_KOREA_POST;
                    break;
                case 4425:
                    qf3 = Qf3.PROVIDER_CN_AUTONAVI;
                    break;
                case 4426:
                    qf3 = Qf3.PROVIDER_MINED_POI;
                    break;
                case 4427:
                    qf3 = Qf3.PROVIDER_ML_INFOMAP;
                    break;
                case 4428:
                    qf3 = Qf3.PROVIDER_SNOOPER;
                    break;
                case 4429:
                    qf3 = Qf3.PROVIDER_GEOSISTEMAS;
                    break;
                case 4430:
                    qf3 = Qf3.PROVIDER_AFRIGIS;
                    break;
                case 4431:
                    qf3 = Qf3.PROVIDER_TRANSNAVICOM;
                    break;
                case 4432:
                    qf3 = Qf3.PROVIDER_EASYCONNECT;
                    break;
                case 4433:
                    qf3 = Qf3.PROVIDER_LANTMATERIET;
                    break;
                case 4434:
                    qf3 = Qf3.PROVIDER_LOGICA;
                    break;
                case 4435:
                    qf3 = Qf3.PROVIDER_MAPKING;
                    break;
                case 4436:
                    qf3 = Qf3.PROVIDER_DIANPING;
                    break;
                case 4437:
                    qf3 = Qf3.PROVIDER_GEONAV;
                    break;
                case 4438:
                    qf3 = Qf3.PROVIDER_HEIBONSHA;
                    break;
                case 4439:
                    qf3 = Qf3.PROVIDER_DEUTSCHE_TELEKOM;
                    break;
                case 4440:
                    qf3 = Qf3.PROVIDER_LINGUISTIC_DATA_CONSORTIUM;
                    break;
                case 4441:
                    qf3 = Qf3.PROVIDER_ACXIOM;
                    break;
                case 4442:
                    qf3 = Qf3.PROVIDER_DUN_AND_BRADSTREET;
                    break;
                case 4443:
                    qf3 = Qf3.PROVIDER_FEDERAL_AVIATION_ADMINISTRATION;
                    break;
                case 4444:
                    qf3 = Qf3.PROVIDER_INFOUSA;
                    break;
                case 4445:
                    qf3 = Qf3.PROVIDER_THOMSON_LOCAL;
                    break;
                case 4446:
                    qf3 = Qf3.PROVIDER_TELEFONICA_PUBLICIDAD_E_INFORMACION;
                    break;
                case 4447:
                    qf3 = Qf3.PROVIDER_WIKIPEDIA;
                    break;
                case 4448:
                    qf3 = Qf3.PROVIDER_INFOBEL;
                    break;
                case 4449:
                    qf3 = Qf3.PROVIDER_MX_GOVERNMENT;
                    break;
                case 4450:
                    qf3 = Qf3.PROVIDER_TELEGATE;
                    break;
                case 4451:
                    qf3 = Qf3.PROVIDER_TELELISTAS;
                    break;
                case 4452:
                    qf3 = Qf3.PROVIDER_MAPCITY;
                    break;
                case 4453:
                    qf3 = Qf3.PROVIDER_EXPLAINER_DC;
                    break;
                case 4454:
                    qf3 = Qf3.PROVIDER_DAIKEI;
                    break;
                case 4455:
                    qf3 = Qf3.PROVIDER_NL_CHAMBER_OF_COMMERCE;
                    break;
                case 4456:
                    qf3 = Qf3.PROVIDER_KOREA_INFO_SERVICE;
                    break;
                case 4457:
                    qf3 = Qf3.PROVIDER_WIKITRAVEL;
                    break;
                case 4458:
                    qf3 = Qf3.PROVIDER_FLICKR;
                    break;
                case 4459:
                    qf3 = Qf3.PROVIDER_DIANCO;
                    break;
                case 4460:
                    qf3 = Qf3.PROVIDER_VOLT_DELTA;
                    break;
                case 4461:
                    qf3 = Qf3.PROVIDER_SG_GOVERNMENT;
                    break;
                case 4462:
                    qf3 = Qf3.PROVIDER_MAPBAR;
                    break;
                case 4463:
                    qf3 = Qf3.PROVIDER_LONGTU;
                    break;
                case 4464:
                    qf3 = Qf3.PROVIDER_SA_GOVERNMENT;
                    break;
                case 4465:
                    qf3 = Qf3.PROVIDER_PEAKLIST;
                    break;
                case 4466:
                    qf3 = Qf3.PROVIDER_LOCAL_BUSINESS_CENTER;
                    break;
                case 4467:
                    qf3 = Qf3.PROVIDER_LOCAL_FEED_XML;
                    break;
                case 4468:
                    qf3 = Qf3.PROVIDER_WEB;
                    break;
                case 4469:
                    qf3 = Qf3.PROVIDER_RAILS_TO_TRAILS;
                    break;
                case 4470:
                    qf3 = Qf3.PROVIDER_INDIACOM;
                    break;
                case 4471:
                    qf3 = Qf3.PROVIDER_INFOMEDIA;
                    break;
                case 4472:
                    qf3 = Qf3.PROVIDER_PICASA;
                    break;
                case 4473:
                    qf3 = Qf3.PROVIDER_AT_GOVERNMENT;
                    break;
                case 4474:
                    qf3 = Qf3.PROVIDER_NO_GOVERNMENT;
                    break;
                case 4475:
                    qf3 = Qf3.PROVIDER_CH_GOVERNMENT;
                    break;
                case 4476:
                    qf3 = Qf3.PROVIDER_NAVIT;
                    break;
                case 4477:
                    qf3 = Qf3.PROVIDER_GEOSEARCH;
                    break;
                case 4478:
                    qf3 = Qf3.PROVIDER_DE_GOVERNMENT;
                    break;
                case 4479:
                    qf3 = Qf3.PROVIDER_SCHOBER_GROUP;
                    break;
                case 4480:
                    qf3 = Qf3.PROVIDER_MIREO;
                    break;
                case 4481:
                    qf3 = Qf3.PROVIDER_PUBLIC_MUNICIPALITY;
                    break;
                case 4482:
                    qf3 = Qf3.PROVIDER_MAPCUBE;
                    break;
                case 4483:
                    qf3 = Qf3.PROVIDER_3D_REALITYMAPS;
                    break;
                case 4484:
                    qf3 = Qf3.PROVIDER_DEUTSCHES_ZENTRUM_FUR_LUFT_UND_RAUMFAHRT;
                    break;
                case 4485:
                    qf3 = Qf3.PROVIDER_3D_CITIES_SOCIEDADE_ANONIMA;
                    break;
                case 4486:
                    qf3 = Qf3.PROVIDER_DISNEY;
                    break;
                case 4487:
                    qf3 = Qf3.PROVIDER_CYBERCITY;
                    break;
                case 4488:
                    qf3 = Qf3.PROVIDER_PRECISION_LIGHTWORKS_MODELWORKS;
                    break;
                case 4489:
                    qf3 = Qf3.PROVIDER_VIRTUAL_HUNGARY_LIMITED;
                    break;
                case 4490:
                    qf3 = Qf3.PROVIDER_VIRTUEL_CITY;
                    break;
                case 4491:
                    qf3 = Qf3.PROVIDER_SCREAMPOINT_INTERNATIONAL;
                    break;
                case 4492:
                    qf3 = Qf3.PROVIDER_AGENTSCHAP_VOOR_GEOGRAFISCHE_INFORMATIE_VLAANDEREN;
                    break;
                case 4493:
                    qf3 = Qf3.PROVIDER_FR_GOVERNMENT;
                    break;
                case 4494:
                    qf3 = Qf3.PROVIDER_DIADIEM;
                    break;
                case 4495:
                    qf3 = Qf3.PROVIDER_THE_WEATHER_CHANNEL;
                    break;
                case 4496:
                    qf3 = Qf3.PROVIDER_COWI;
                    break;
                case 4497:
                    qf3 = Qf3.PROVIDER_FALKPLAN_ANDES;
                    break;
                case 4498:
                    qf3 = Qf3.PROVIDER_NL_GOVERNMENT;
                    break;
                case 4499:
                    qf3 = Qf3.PROVIDER_DIGITAL_MAP_PRODUCTS;
                    break;
                case 4500:
                    qf3 = Qf3.PROVIDER_SILICE_DIGITAL;
                    break;
                case 4501:
                    qf3 = Qf3.PROVIDER_TYDAC;
                    break;
                case 4502:
                    qf3 = Qf3.PROVIDER_ALBRECHT_GOLF;
                    break;
                case 4503:
                    qf3 = Qf3.PROVIDER_HEALTH_CH;
                    break;
                case 4504:
                    qf3 = Qf3.PROVIDER_VISITDENMARK;
                    break;
                case 4505:
                    qf3 = Qf3.PROVIDER_FLYHERE;
                    break;
                case 4506:
                    qf3 = Qf3.PROVIDER_DIGITAL_DATA_SERVICES;
                    break;
                case 4507:
                    qf3 = Qf3.PROVIDER_MECOMO;
                    break;
                case 4508:
                    qf3 = Qf3.PROVIDER_ZA_GOVERNMENT;
                    break;
                case 4509:
                    qf3 = Qf3.PROVIDER_SENSIS;
                    break;
                case 4510:
                    qf3 = Qf3.PROVIDER_JJCONNECT;
                    break;
                case 4511:
                    qf3 = Qf3.PROVIDER_OPPLYSNINGEN;
                    break;
                case 4512:
                    qf3 = Qf3.PROVIDER_TELLUS;
                    break;
                case 4513:
                    qf3 = Qf3.PROVIDER_IQONIA;
                    break;
                case 4514:
                    qf3 = Qf3.PROVIDER_BE_GOVERNMENT;
                    break;
                case 4515:
                    qf3 = Qf3.PROVIDER_YELLOWMAP_AG;
                    break;
                case 4516:
                    qf3 = Qf3.PROVIDER_STIFTUNG_GESUNDHEIT;
                    break;
                case 4517:
                    qf3 = Qf3.PROVIDER_GIATA;
                    break;
                case 4518:
                    qf3 = Qf3.PROVIDER_SANPARKS;
                    break;
                case 4519:
                    qf3 = Qf3.PROVIDER_CENTRE_DINFORMATIQUE_POUR_LA_REGION_BRUXELLOISE;
                    break;
                case 4520:
                    qf3 = Qf3.PROVIDER_INFOPORTUGAL;
                    break;
                case 4521:
                    qf3 = Qf3.PROVIDER_NEGOCIOS_DE_TELECOMUNICACOES_E_SISTEMAS_DE_INFORMACAO;
                    break;
                case 4522:
                    qf3 = Qf3.PROVIDER_COLLINS_BARTHOLOMEW;
                    break;
                case 4523:
                    qf3 = Qf3.PROVIDER_PROTECT_PLANET_OCEAN;
                    break;
                case 4524:
                    qf3 = Qf3.PROVIDER_KARTTAKESKUS;
                    break;
                case 4525:
                    qf3 = Qf3.PROVIDER_FI_GOVERNMENT;
                    break;
                case 4526:
                    qf3 = Qf3.PROVIDER_GB_GOVERNMENT;
                    break;
                case 4527:
                    qf3 = Qf3.PROVIDER_EPSILON;
                    break;
                case 4528:
                    qf3 = Qf3.PROVIDER_PARTNER_FRONT_END;
                    break;
                case 4529:
                    qf3 = Qf3.PROVIDER_CARTESIA;
                    break;
                case 4530:
                    qf3 = Qf3.PROVIDER_SE_GOVERNMENT;
                    break;
                case 4531:
                    qf3 = Qf3.PROVIDER_IE_GOVERNMENT;
                    break;
                case 4532:
                    qf3 = Qf3.PROVIDER_LU_GOVERNMENT;
                    break;
                case 4533:
                    qf3 = Qf3.PROVIDER_MAPFLOW;
                    break;
                case 4534:
                    qf3 = Qf3.PROVIDER_TKARTOR;
                    break;
                case 4535:
                    qf3 = Qf3.PROVIDER_JUMPSTART;
                    break;
                case 4536:
                    qf3 = Qf3.PROVIDER_EPTISA;
                    break;
                case 4537:
                    qf3 = Qf3.PROVIDER_MC_GOVERNMENT;
                    break;
                case 4538:
                    qf3 = Qf3.PROVIDER_MONOLIT;
                    break;
                case 4539:
                    qf3 = Qf3.PROVIDER_ENVIRONMENTAL_SYSTEMS_RESEARCH_INSTITUTE;
                    break;
                case 4540:
                    qf3 = Qf3.PROVIDER_MODIS;
                    break;
                case 4541:
                    qf3 = Qf3.PROVIDER_GEOX;
                    break;
                case 4542:
                    qf3 = Qf3.PROVIDER_GEODIRECTORY;
                    break;
                case 4543:
                    qf3 = Qf3.PROVIDER_GEOPLAN;
                    break;
                case 4544:
                    qf3 = Qf3.PROVIDER_INFODIREKT;
                    break;
                case 4545:
                    qf3 = Qf3.PROVIDER_GEOGLOBAL;
                    break;
                case 4546:
                    qf3 = Qf3.PROVIDER_DEUTSCHE_POST;
                    break;
                case 4547:
                    qf3 = Qf3.PROVIDER_TRACASA;
                    break;
                case 4548:
                    qf3 = Qf3.PROVIDER_CORREOS;
                    break;
                case 4549:
                    qf3 = Qf3.PROVIDER_ES_GOVERNMENT;
                    break;
                case 4550:
                    qf3 = Qf3.PROVIDER_EDIMAP;
                    break;
                case 4551:
                    qf3 = Qf3.PROVIDER_VERIZON;
                    break;
                case 4552:
                    qf3 = Qf3.PROVIDER_NATIONAL_GEOGRAPHIC_MAPS;
                    break;
                case 4553:
                    qf3 = Qf3.PROVIDER_PROMAPS;
                    break;
                case 4554:
                    qf3 = Qf3.PROVIDER_CONSODATA;
                    break;
                case 4555:
                    qf3 = Qf3.PROVIDER_DE_AGOSTINI;
                    break;
                case 4556:
                    qf3 = Qf3.PROVIDER_FEDERPARCHI;
                    break;
                case 4557:
                    qf3 = Qf3.PROVIDER_NAVIGO;
                    break;
                case 4558:
                    qf3 = Qf3.PROVIDER_ITALIAMAPPE;
                    break;
                case 4559:
                    qf3 = Qf3.PROVIDER_CZECOT;
                    break;
                case 4560:
                    qf3 = Qf3.PROVIDER_NATURAL_EARTH;
                    break;
                case 4561:
                    qf3 = Qf3.PROVIDER_REGIO;
                    break;
                case 4562:
                    qf3 = Qf3.PROVIDER_SHIPWRECK_CENTRAL;
                    break;
                case 4563:
                    qf3 = Qf3.PROVIDER_RUTGERS_STATE_UNIVERSITY;
                    break;
                case 4564:
                    qf3 = Qf3.PROVIDER_TWINICE;
                    break;
                case 4565:
                    qf3 = Qf3.PROVIDER_NORTHERN_IRELAND_TOURIST_BOARD;
                    break;
                case 4566:
                    qf3 = Qf3.PROVIDER_INFOGROUP;
                    break;
                case 4567:
                    qf3 = Qf3.PROVIDER_TNET;
                    break;
                case 4568:
                    qf3 = Qf3.PROVIDER_CTT_CORREIOS_DE_PORTUGAL;
                    break;
                case 4569:
                    qf3 = Qf3.PROVIDER_EUROPARC;
                    break;
                case 4570:
                    qf3 = Qf3.PROVIDER_IUPPITER;
                    break;
                case 4571:
                    qf3 = Qf3.PROVIDER_MICHAEL_BAUER_INTERNATIONAL;
                    break;
                case 4572:
                    qf3 = Qf3.PROVIDER_LEPTON;
                    break;
                case 4573:
                    qf3 = Qf3.PROVIDER_MAPPOINT;
                    break;
                case 4574:
                    qf3 = Qf3.PROVIDER_GEODATA;
                    break;
                case 4575:
                    qf3 = Qf3.PROVIDER_RU_GOVERNMENT;
                    break;
                case 4576:
                    qf3 = Qf3.PROVIDER_BR_GOVERNMENT;
                    break;
                case 4577:
                    qf3 = Qf3.PROVIDER_AZAVEA;
                    break;
                case 4578:
                    qf3 = Qf3.PROVIDER_NORTHSTAR;
                    break;
                case 4579:
                    qf3 = Qf3.PROVIDER_COMMEDI;
                    break;
                case 4580:
                    qf3 = Qf3.PROVIDER_NEXUS_GEOGRAFICS;
                    break;
                case 4581:
                    qf3 = Qf3.PROVIDER_INFOERA;
                    break;
                case 4582:
                    qf3 = Qf3.PROVIDER_AD_GOVERNMENT;
                    break;
                case 4583:
                    qf3 = Qf3.PROVIDER_MAXXIMA;
                    break;
                case 4584:
                    qf3 = Qf3.PROVIDER_SI_GOVERNMENT;
                    break;
                case 4585:
                    qf3 = Qf3.PROVIDER_TRANSPORT_HI_TECH_CONSULTANTS;
                    break;
                case 4586:
                    qf3 = Qf3.PROVIDER_L1_TECHNOLOGIES;
                    break;
                case 4587:
                    qf3 = Qf3.PROVIDER_TELEMEDIA;
                    break;
                case 4588:
                    qf3 = Qf3.PROVIDER_CDCOM_PROGOROD;
                    break;
                case 4589:
                    qf3 = Qf3.PROVIDER_MIT_CITYGUIDE;
                    break;
                case 4590:
                    qf3 = Qf3.PROVIDER_SUNCART;
                    break;
                case 4591:
                    qf3 = Qf3.PROVIDER_MICROMAPPER;
                    break;
                case 4592:
                    qf3 = Qf3.PROVIDER_RICHI;
                    break;
                case 4593:
                    qf3 = Qf3.PROVIDER_FORUM44;
                    break;
                case 4594:
                    qf3 = Qf3.PROVIDER_SEAT;
                    break;
                case 4595:
                    qf3 = Qf3.PROVIDER_VALASSIS;
                    break;
                case 4596:
                    qf3 = Qf3.PROVIDER_NAVICOM;
                    break;
                case 4597:
                    qf3 = Qf3.PROVIDER_COLTRACK;
                    break;
                case 4598:
                    qf3 = Qf3.PROVIDER_PSMA_AUSTRALIA;
                    break;
                case 4599:
                    qf3 = Qf3.PROVIDER_PT_DUTA_ASTAKONA_GIRINDA;
                    break;
                case 4600:
                    qf3 = Qf3.PROVIDER_CA_GOVERNMENT;
                    break;
                case 4601:
                    qf3 = Qf3.PROVIDER_TOCTOC;
                    break;
                case 4602:
                    qf3 = Qf3.PROVIDER_RMSI;
                    break;
                case 4603:
                    qf3 = Qf3.PROVIDER_TRUE_TECHNOLOGY;
                    break;
                case 4604:
                    qf3 = Qf3.PROVIDER_INCREMENT_P_CORPORATION;
                    break;
                case 4605:
                    qf3 = Qf3.PROVIDER_GOJAVAS;
                    break;
                case 4606:
                    qf3 = Qf3.PROVIDER_GEOINFORMATION_GROUP;
                    break;
                case 4607:
                    qf3 = Qf3.PROVIDER_CYBERSOFT;
                    break;
                case 4608:
                    qf3 = Qf3.PROVIDER_TSENTR_EFFEKTIVNYKH_TEKHNOLOGIY;
                    break;
                case 4609:
                    qf3 = Qf3.PROVIDER_EE_GOVERNMENT;
                    break;
                case 4610:
                    qf3 = Qf3.PROVIDER_GASBUDDY;
                    break;
                case 4611:
                    qf3 = Qf3.PROVIDER_DK_GOVERNMENT;
                    break;
                case 71105:
                    qf3 = Qf3.PROVIDER_INFOUSA_NIXIE;
                    break;
                case 71377:
                    qf3 = Qf3.PROVIDER_SG_LAND_TRANSPORT_AUTHORITY;
                    break;
                case 71425:
                    qf3 = Qf3.PROVIDER_SA_SAUDI_POST;
                    break;
                case 72129:
                    qf3 = Qf3.PROVIDER_ZA_RURAL_DEVELOPMENT_LAND_REFORM;
                    break;
                case 72481:
                    qf3 = Qf3.PROVIDER_SE_TRAFIKVERKET;
                    break;
                case 72482:
                    qf3 = Qf3.PROVIDER_SE_NATURVARDSVERKET;
                    break;
                case 72497:
                    qf3 = Qf3.PROVIDER_IE_ORDNANCE_SURVEY_IRELAND;
                    break;
                case 72513:
                    qf3 = Qf3.PROVIDER_LU_P_AND_T_LUXEMBOURG;
                    break;
                case 72514:
                    qf3 = Qf3.PROVIDER_LU_ADMINISTRATION_DU_CADASTRE_ET_DE_LA_TOPOGRAPHIE;
                    break;
                case 72515:
                    qf3 = Qf3.PROVIDER_LU_NATIONAL_TOURIST_OFFICE;
                    break;
                case 72593:
                    qf3 = Qf3.PROVIDER_MC_PRINCIPAUTE_DE_MONACO;
                    break;
                case 72785:
                    qf3 = Qf3.PROVIDER_ES_CENTRO_NACIONAL_DE_INFORMACION_GEOGRAFICA;
                    break;
                case 73201:
                    qf3 = Qf3.PROVIDER_RU_FNS_KLADR;
                    break;
                case 73217:
                    qf3 = Qf3.PROVIDER_BR_INSTITUTO_BRASILEIRO_DO_MEIO_AMBIENTE_E_DOS_RECURSOS_NATURAIS_RENOVAVEIS;
                    break;
                case 73218:
                    qf3 = Qf3.PROVIDER_BR_MINISTERIO_DO_MEIO_AMBIENTE;
                    break;
                case 73219:
                    qf3 = Qf3.PROVIDER_BR_AGENCIA_NACIONAL_DE_AGUAS;
                    break;
                case 73220:
                    qf3 = Qf3.PROVIDER_BR_INSTITUTO_BRASILEIRO_DE_GEOGRAFIA_E_ESTATISTICA;
                    break;
                case 73221:
                    qf3 = Qf3.PROVIDER_BR_FUNDACAO_NACIONAL_DO_INDIO;
                    break;
                case 73222:
                    qf3 = Qf3.PROVIDER_BR_DEPARTAMENTO_NACIONAL_DE_INFRAESTRUTURA_DE_TRANSPORTES;
                    break;
                case 73313:
                    qf3 = Qf3.PROVIDER_AD_AREA_DE_CARTOGRAFIA;
                    break;
                case 73345:
                    qf3 = Qf3.PROVIDER_SI_AGENCY_FOR_ENVIRONMENT;
                    break;
                case 73601:
                    qf3 = Qf3.PROVIDER_STATISTICS_CANADA;
                    break;
                case 73745:
                    qf3 = Qf3.PROVIDER_EE_MAA_AMET;
                    break;
                case 73777:
                    qf3 = Qf3.PROVIDER_DK_GEODATASTYRELSEN;
                    break;
                case 73905:
                    qf3 = Qf3.PROVIDER_TW_MINISTRY_OF_THE_INTERIOR_SURVEYING_AND_MAPPING_CENTER;
                    break;
                case 74049:
                    qf3 = Qf3.PROVIDER_ISTITUTO_GEOGRAFICO_MILITARE;
                    break;
                case 74353:
                    qf3 = Qf3.PROVIDER_KR_MOLIT;
                    break;
                case 74354:
                    qf3 = Qf3.PROVIDER_KR_MINISTRY_OF_THE_INTERIOR_AND_SAFETY;
                    break;
                case 74545:
                    qf3 = Qf3.PROVIDER_JP_MINISTRY_OF_THE_ENVIRONMENT;
                    break;
                case 74897:
                    qf3 = Qf3.PROVIDER_NZ_LINZ;
                    break;
                case 74898:
                    qf3 = Qf3.PROVIDER_NZ_DOC;
                    break;
                case 75297:
                    qf3 = Qf3.PROVIDER_SURVEY_OF_INDIA;
                    break;
                case 75530:
                    qf3 = Qf3.PROVIDER_ZEST;
                    break;
                case 75531:
                    qf3 = Qf3.PROVIDER_EZVOLT;
                    break;
                case 75532:
                    qf3 = Qf3.PROVIDER_JOLT;
                    break;
                case 75533:
                    qf3 = Qf3.PROVIDER_CHARGESMITH;
                    break;
                case 75534:
                    qf3 = Qf3.PROVIDER_PLUGO;
                    break;
                case 1120225:
                    qf3 = Qf3.PROVIDER_GOOGLE_GT_BASEMAP_UPLOAD;
                    break;
                case 1120241:
                    qf3 = Qf3.PROVIDER_GOOGLE_ADSDB;
                    break;
                case 1120242:
                    qf3 = Qf3.PROVIDER_GOOGLE_MACHINE_TRANSLITERATION;
                    break;
                case 1120243:
                    qf3 = Qf3.PROVIDER_GOOGLE_TRAVELSEARCH;
                    break;
                case 1120244:
                    qf3 = Qf3.PROVIDER_GOOGLE_PANORAMIO;
                    break;
                case 1120245:
                    qf3 = Qf3.PROVIDER_GOOGLE_YOUTUBE;
                    break;
                case 1120246:
                    qf3 = Qf3.PROVIDER_GOOGLE_OLD;
                    break;
                case 1120247:
                    qf3 = Qf3.PROVIDER_GOOGLE_STREETVIEW;
                    break;
                case 1120248:
                    qf3 = Qf3.PROVIDER_GOOGLE_ZIPIT;
                    break;
                case 1120249:
                    qf3 = Qf3.PROVIDER_GOOGLE_OYSTER_CONNECT_ROUTES;
                    break;
                case 1120250:
                    qf3 = Qf3.PROVIDER_GOOGLE_GOLDEN;
                    break;
                case 1120251:
                    qf3 = Qf3.PROVIDER_GOOGLE_INNERSPACE;
                    break;
                case 1120252:
                    qf3 = Qf3.PROVIDER_GOOGLE_MAPSEARCH;
                    break;
                case 1120253:
                    qf3 = Qf3.PROVIDER_GOOGLE_CATEGORIES_TEAM;
                    break;
                case 1120254:
                    qf3 = Qf3.PROVIDER_GOOGLE_CROWDSENSUS;
                    break;
                case 1123121:
                    qf3 = Qf3.PROVIDER_US_GNIS;
                    break;
                case 1123122:
                    qf3 = Qf3.PROVIDER_US_LANDSAT;
                    break;
                case 1123137:
                    qf3 = Qf3.PROVIDER_US_NGA_GNS;
                    break;
                case 1147153:
                    qf3 = Qf3.PROVIDER_US_PUBLIC_MUNICIPALITY_WEBSTER_TEXAS;
                    break;
                case 1147154:
                    qf3 = Qf3.PROVIDER_US_PUBLIC_MUNICIPALITY_AMHERST_MASSACHUSETTS;
                    break;
                case 1147155:
                    qf3 = Qf3.PROVIDER_US_PUBLIC_MUNICIPALITY_BLOOMINGTON_INDIANA;
                    break;
                case 1147156:
                    qf3 = Qf3.PROVIDER_US_PUBLIC_MUNICIPALITY_PASADENA_CALIFORNIA;
                    break;
                case 1147157:
                    qf3 = Qf3.PROVIDER_US_PUBLIC_MUNICIPALITY_CHULA_VISTA_CALIFORNIA;
                    break;
                case 1147158:
                    qf3 = Qf3.PROVIDER_US_PUBLIC_MUNICIPALITY_TEMPE_ARIZONA;
                    break;
                case 1147159:
                    qf3 = Qf3.PROVIDER_US_PUBLIC_MUNICIPALITY_COLUMBUS_OHIO;
                    break;
                case 1147160:
                    qf3 = Qf3.PROVIDER_US_PUBLIC_MUNICIPALITY_PORTAGE_MICHIGAN;
                    break;
                case 1147161:
                    qf3 = Qf3.PROVIDER_US_PUBLIC_MUNICIPALITY_GEORGETOWN_KENTUCKY;
                    break;
                case 1147162:
                    qf3 = Qf3.PROVIDER_US_PUBLIC_MUNICIPALITY_GREENVILLE_SOUTH_CAROLINA;
                    break;
                case 1147163:
                    qf3 = Qf3.PROVIDER_US_PUBLIC_MUNICIPALITY_NASHVILLE_TENNESSEE;
                    break;
                case 1147164:
                    qf3 = Qf3.PROVIDER_US_PUBLIC_MUNICIPALITY_WASHINGTON_DISTRICT_OF_COLUMBIA;
                    break;
                case 1147165:
                    qf3 = Qf3.PROVIDER_US_PUBLIC_MUNICIPALITY_BOULDER_COLORADO;
                    break;
                case 1147169:
                    qf3 = Qf3.PROVIDER_NZ_PUBLIC_MUNICIPALITY_ENVIRONMENT_BAY;
                    break;
                case 1147185:
                    qf3 = Qf3.PROVIDER_PL_PUBLIC_MUNICIPALITY_BIELSKO_BIALA;
                    break;
                case 1147201:
                    qf3 = Qf3.PROVIDER_DE_PUBLIC_MUNICIPALITY_FRANKFURT;
                    break;
                case 1147202:
                    qf3 = Qf3.PROVIDER_DE_PUBLIC_MUNICIPALITY_HAMBURG;
                    break;
                case 1147203:
                    qf3 = Qf3.PROVIDER_DE_PUBLIC_MUNICIPALITY_KARLSRUHE;
                    break;
                case 1147217:
                    qf3 = Qf3.PROVIDER_PT_PUBLIC_MUNICIPALITY_SANTA_CRUZ;
                    break;
                case 1147233:
                    qf3 = Qf3.PROVIDER_AT_PUBLIC_MUNICIPALITY_KLAGENFURT;
                    break;
                case 1147234:
                    qf3 = Qf3.PROVIDER_AT_PUBLIC_MUNICIPALITY_LINZ;
                    break;
                case 1147249:
                    qf3 = Qf3.PROVIDER_ES_PUBLIC_MUNICIPALITY_AZKOITIA;
                    break;
                case 1147250:
                    qf3 = Qf3.PROVIDER_ES_PUBLIC_MUNICIPALITY_BEASAIN;
                    break;
                case 1147251:
                    qf3 = Qf3.PROVIDER_ES_PUBLIC_MUNICIPALITY_GIRONA;
                    break;
                case 1147252:
                    qf3 = Qf3.PROVIDER_ES_PUBLIC_MUNICIPALITY_SAN_SEBASTIAN;
                    break;
                case 1147253:
                    qf3 = Qf3.PROVIDER_ES_PUBLIC_MUNICIPALITY_CATALUNYA;
                    break;
                case 1147254:
                    qf3 = Qf3.PROVIDER_ES_PUBLIC_MUNICIPALITY_HONDARRIBIA;
                    break;
                case 1147265:
                    qf3 = Qf3.PROVIDER_AU_PUBLIC_MUNICIPALITY_LAUNCESTON_TASMANIA;
                    break;
                case 1147281:
                    qf3 = Qf3.PROVIDER_IS_PUBLIC_MUNICIPALITY_REYKJAVIK;
                    break;
                case 1147297:
                    qf3 = Qf3.PROVIDER_NL_PUBLIC_MUNICIPALITY_AMELSTEVEEN;
                    break;
                case 1147313:
                    qf3 = Qf3.PROVIDER_BE_PUBLIC_MUNICIPALITY_ANTWERPEN;
                    break;
                case 1147329:
                    qf3 = Qf3.PROVIDER_CA_PUBLIC_MUNICIPALITY_FREDERICTON_NEW_BRUNSWICK;
                    break;
                case 1147330:
                    qf3 = Qf3.PROVIDER_CA_PUBLIC_MUNICIPALITY_KAMLOOPS_BRITISH_COLUMBIA;
                    break;
                case 1147331:
                    qf3 = Qf3.PROVIDER_CA_PUBLIC_MUNICIPALITY_NANAIMO_BRITISH_COLUMBIA;
                    break;
                case 1147332:
                    qf3 = Qf3.PROVIDER_CA_PUBLIC_MUNICIPALITY_BANFF_ALBERTA;
                    break;
                case 1147333:
                    qf3 = Qf3.PROVIDER_CA_PUBLIC_MUNICIPALITY_CALGARY_ALBERTA;
                    break;
                case 1147334:
                    qf3 = Qf3.PROVIDER_CA_PUBLIC_MUNICIPALITY_TORONTO_ONTARIO;
                    break;
                case 1147345:
                    qf3 = Qf3.PROVIDER_SE_PUBLIC_MUNICIPALITY_UMEA;
                    break;
                case 1147361:
                    qf3 = Qf3.PROVIDER_UA_PUBLIC_MUNICIPALITY_KHARKIV;
                    break;
                case 1147377:
                    qf3 = Qf3.PROVIDER_OTHER_PUBLIC_MUNICIPALITY;
                    break;
                case 1147378:
                    qf3 = Qf3.PROVIDER_FR_PUBLIC_MUNICIPALITY;
                    break;
                case 1147379:
                    qf3 = Qf3.PROVIDER_SG_PUBLIC_MUNICIPALITY;
                    break;
                case 1147380:
                    qf3 = Qf3.PROVIDER_BR_PUBLIC_MUNICIPALITY;
                    break;
                case 17923953:
                    qf3 = Qf3.PROVIDER_GOOGLE_STREETVIEW_BIZVIEW;
                    break;
                case 17924081:
                    qf3 = Qf3.PROVIDER_GOOGLE_LOCAL_ALGORITHMIC_IDENTITY;
                    break;
                case 17924082:
                    qf3 = Qf3.PROVIDER_GOOGLE_FREEBASE;
                    break;
                case 17924083:
                    qf3 = Qf3.PROVIDER_GOOGLE_HOTELADS;
                    break;
                case 17924084:
                    qf3 = Qf3.PROVIDER_GOOGLE_AUTHORITY_PAGES;
                    break;
                case 17924085:
                    qf3 = Qf3.PROVIDER_GOOGLE_PLACES_API;
                    break;
                case 17924086:
                    qf3 = Qf3.PROVIDER_GOOGLE_NAMEHEATMAP;
                    break;
                case 17924087:
                    qf3 = Qf3.PROVIDER_GOOGLE_MAPMAKER;
                    break;
                case 17924088:
                    qf3 = Qf3.PROVIDER_GOOGLE_LOCAL_CLUSTERING_OPERATOR_OVERRIDE;
                    break;
                case 17924089:
                    qf3 = Qf3.PROVIDER_GOOGLE_SERVED_ON_MAPMAKER;
                    break;
                case 17924090:
                    qf3 = Qf3.PROVIDER_GOOGLE_GT_LOCAL;
                    break;
                case 17924091:
                    qf3 = Qf3.PROVIDER_GOOGLE_LOGS_RANKING_SIGNALS;
                    break;
                case 17924092:
                    qf3 = Qf3.PROVIDER_GOOGLE_ENTITY_NAVBOOST;
                    break;
                case 17924093:
                    qf3 = Qf3.PROVIDER_GOOGLE_RELATED_PLACES;
                    break;
                case 17924094:
                    qf3 = Qf3.PROVIDER_GOOGLE_KNOWN_FOR_TERMS;
                    break;
                case 18358033:
                    qf3 = Qf3.PROVIDER_OTHER_PUBLIC_MUNICIPALITY_AQUA_CALIENTE_CAHUILLA_INDIANS;
                    break;
                case 18358049:
                    qf3 = Qf3.PROVIDER_FR_PUBLIC_MUNICIPALITY_PONT_AUDEMER;
                    break;
                case 18358050:
                    qf3 = Qf3.PROVIDER_FR_PUBLIC_MUNICIPALITY_BORDEAUX;
                    break;
                case 18358081:
                    qf3 = Qf3.PROVIDER_BR_PUBLIC_MUNICIPALITY_RIO_DE_JANEIRO;
                    break;
                case 286732289:
                    qf3 = Qf3.PROVIDER_GOOGLE_GT_FUSION;
                    break;
                case 286732290:
                    qf3 = Qf3.PROVIDER_GOOGLE_ZAGAT_CMS;
                    break;
                case 286732291:
                    qf3 = Qf3.PROVIDER_GOOGLE_PLACE_NAVBOOST;
                    break;
                case 286732292:
                    qf3 = Qf3.PROVIDER_GOOGLE_FOOTPRINT;
                    break;
                case 286732293:
                    qf3 = Qf3.PROVIDER_GOOGLE_PRODUCT_TERMS;
                    break;
                case 286732294:
                    qf3 = Qf3.PROVIDER_GOOGLE_POINTCARDS;
                    break;
                case 286732295:
                    qf3 = Qf3.PROVIDER_GOOGLE_BUSINESS_CHAINS;
                    break;
                case 286732296:
                    qf3 = Qf3.PROVIDER_GOOGLE_LOCAL_SUMMARIZATION;
                    break;
                case 286732297:
                    qf3 = Qf3.PROVIDER_GOOGLE_PRONUNCIATIONS;
                    break;
                case 286732298:
                    qf3 = Qf3.PROVIDER_GOOGLE_DUMPLING;
                    break;
                case 286732299:
                    qf3 = Qf3.PROVIDER_GOOGLE_DISTILLERY;
                    break;
                case 286732300:
                    qf3 = Qf3.PROVIDER_GOOGLE_LOCAL_ATTRIBUTE_SUMMARIZATION;
                    break;
                case 286732301:
                    qf3 = Qf3.PROVIDER_GOOGLE_RELATION_MINER;
                    break;
                case 286732302:
                    qf3 = Qf3.PROVIDER_GOOGLE_MAPSPAM;
                    break;
                case 286732303:
                    qf3 = Qf3.PROVIDER_GOOGLE_ROSE;
                    break;
                case 286732304:
                    qf3 = Qf3.PROVIDER_GOOGLE_LOCAL_PLACE_RATINGS;
                    break;
                case 286732305:
                    qf3 = Qf3.PROVIDER_GOOGLE_WIPEOUT;
                    break;
                case 286732306:
                    qf3 = Qf3.PROVIDER_GOOGLE_KNOWLEDGE_GRAPH;
                    break;
                case 286732307:
                    qf3 = Qf3.PROVIDER_GOOGLE_BEEGEES;
                    break;
                case 286732308:
                    qf3 = Qf3.PROVIDER_GOOGLE_REVIEW_SUMMARIZATION;
                    break;
                case 286732309:
                    qf3 = Qf3.PROVIDER_GOOGLE_OFFLINE_NON_CORE_ATTRIBUTE_SUMMARIZATION;
                    break;
                case 286732310:
                    qf3 = Qf3.PROVIDER_GOOGLE_GEO_WORLDMAPS;
                    break;
                case 286732311:
                    qf3 = Qf3.PROVIDER_GOOGLE_GEO_MODERATION;
                    break;
                case 286732312:
                    qf3 = Qf3.PROVIDER_GOOGLE_OYSTER_AUTO_EDITS;
                    break;
                case 286732313:
                    qf3 = Qf3.PROVIDER_GOOGLE_LOCAL_ALCHEMY;
                    break;
                case 286732314:
                    qf3 = Qf3.PROVIDER_GOOGLE_KEROUAC;
                    break;
                case 286732315:
                    qf3 = Qf3.PROVIDER_GOOGLE_MOBRANK;
                    break;
                case 286732316:
                    qf3 = Qf3.PROVIDER_GOOGLE_RAPTURE;
                    break;
                case 286732317:
                    qf3 = Qf3.PROVIDER_GOOGLE_CULTURAL_INSTITUTE;
                    break;
                case 286732318:
                    qf3 = Qf3.PROVIDER_GOOGLE_GEOCODES_FROM_LOCAL_FEEDS;
                    break;
                case 286732319:
                    qf3 = Qf3.PROVIDER_GOOGLE_ATTRIBUTES_FROM_CRAWLED_CHAINS;
                    break;
                case 286732320:
                    qf3 = Qf3.PROVIDER_GOOGLE_TACTILE_MAPS;
                    break;
                case 286732321:
                    qf3 = Qf3.PROVIDER_GOOGLE_MAPS_FOR_MOBILE;
                    break;
                case 286732322:
                    qf3 = Qf3.PROVIDER_GOOGLE_GEO_REALTIME;
                    break;
                case 286732323:
                    qf3 = Qf3.PROVIDER_GOOGLE_PROMINENT_PLACES;
                    break;
                case 286732324:
                    qf3 = Qf3.PROVIDER_GOOGLE_PLACE_ACTIONS;
                    break;
                case 286732325:
                    qf3 = Qf3.PROVIDER_GOOGLE_GT_AUTO_EDITS;
                    break;
                case 286732326:
                    qf3 = Qf3.PROVIDER_GOOGLE_WAZE;
                    break;
                case 286732327:
                    qf3 = Qf3.PROVIDER_GOOGLE_ONTHEGO;
                    break;
                case 286732328:
                    qf3 = Qf3.PROVIDER_GOOGLE_GT_IMPORT;
                    break;
                case 286732329:
                    qf3 = Qf3.PROVIDER_GOOGLE_STRUCTURED_DATA;
                    break;
                case 286732330:
                    qf3 = Qf3.PROVIDER_GOOGLE_HELICOPTER;
                    break;
                case 286732331:
                    qf3 = Qf3.PROVIDER_GOOGLE_ROLLBACK;
                    break;
                case 286732332:
                    qf3 = Qf3.PROVIDER_GOOGLE_RIGHTS_REPAIR;
                    break;
                case 286732333:
                    qf3 = Qf3.PROVIDER_GOOGLE_PERFUME;
                    break;
                case 286732334:
                    qf3 = Qf3.PROVIDER_GOOGLE_MAPS_TRANSLATION;
                    break;
                case 286732335:
                    qf3 = Qf3.PROVIDER_GOOGLE_CALL_ME_MAYBE;
                    break;
                case 286732336:
                    qf3 = Qf3.PROVIDER_GOOGLE_LOCAL_UNIVERSAL;
                    break;
                case 286732337:
                    qf3 = Qf3.PROVIDER_GOOGLE_CROUPIER;
                    break;
                case 286732338:
                    qf3 = Qf3.PROVIDER_GOOGLE_SKYSMART;
                    break;
                case 286732339:
                    qf3 = Qf3.PROVIDER_GOOGLE_RIDDLER;
                    break;
                case 286732340:
                    qf3 = Qf3.PROVIDER_GOOGLE_ROADCLOSURES;
                    break;
                case 286732341:
                    qf3 = Qf3.PROVIDER_GOOGLE_SPORE;
                    break;
                case 286732342:
                    qf3 = Qf3.PROVIDER_GOOGLE_LOCALIZATION;
                    break;
                case 286732343:
                    qf3 = Qf3.PROVIDER_GOOGLE_CATTERMS;
                    break;
                case 286732344:
                    qf3 = Qf3.PROVIDER_GOOGLE_GT_FIELD_OPS;
                    break;
                case 286732345:
                    qf3 = Qf3.PROVIDER_GOOGLE_MATCHMAKER;
                    break;
                case 286732346:
                    qf3 = Qf3.PROVIDER_GOOGLE_ARBITRATION;
                    break;
                case 286732347:
                    qf3 = Qf3.PROVIDER_GOOGLE_BIZBUILDER_OPS;
                    break;
                case 286732348:
                    qf3 = Qf3.PROVIDER_GOOGLE_LOCAL_INVENTORY_ADS;
                    break;
                case 286732349:
                    qf3 = Qf3.PROVIDER_GOOGLE_GT_DRAFTY;
                    break;
                case 286732350:
                    qf3 = Qf3.PROVIDER_GOOGLE_HOTELADS_OPS;
                    break;
                case 286732351:
                    qf3 = Qf3.PROVIDER_GOOGLE_MARKERS;
                    break;
                case 286732352:
                    qf3 = Qf3.PROVIDER_GOOGLE_STATE_MACHINE;
                    break;
                case 286732353:
                    qf3 = Qf3.PROVIDER_GOOGLE_ATTRIBUTES_INFERENCE;
                    break;
                case 286732354:
                    qf3 = Qf3.PROVIDER_GOOGLE_BIKESHARE;
                    break;
                case 286732355:
                    qf3 = Qf3.PROVIDER_GOOGLE_GHOSTWRITER;
                    break;
                case 286732356:
                    qf3 = Qf3.PROVIDER_GOOGLE_EDIT_PLATFORM;
                    break;
                case 286732357:
                    qf3 = Qf3.PROVIDER_GOOGLE_BLUE_GINGER;
                    break;
                case 286732358:
                    qf3 = Qf3.PROVIDER_GOOGLE_GEO_TIGER;
                    break;
                case 286732359:
                    qf3 = Qf3.PROVIDER_GOOGLE_HYADES;
                    break;
                case 286732360:
                    qf3 = Qf3.PROVIDER_GOOGLE_WEBQUARRY;
                    break;
                case 286732361:
                    qf3 = Qf3.PROVIDER_GOOGLE_GEO_MADDEN;
                    break;
                case 286732362:
                    qf3 = Qf3.PROVIDER_GOOGLE_ANDROID_PAY;
                    break;
                case 286732363:
                    qf3 = Qf3.PROVIDER_GOOGLE_OPENING_HOURS_TEAM;
                    break;
                case 286732364:
                    qf3 = Qf3.PROVIDER_GOOGLE_LOCAL_DISCOVERY;
                    break;
                case 286732365:
                    qf3 = Qf3.PROVIDER_GOOGLE_LOCAL_HEALTH;
                    break;
                case 286732366:
                    qf3 = Qf3.PROVIDER_GOOGLE_UGC_MAPS;
                    break;
                case 286732367:
                    qf3 = Qf3.PROVIDER_GOOGLE_FIBER;
                    break;
                case 286732368:
                    qf3 = Qf3.PROVIDER_GOOGLE_REVGEO;
                    break;
                case 286732369:
                    qf3 = Qf3.PROVIDER_GOOGLE_HOTELADS_PARTNER_FRONT_END;
                    break;
                case 286732370:
                    qf3 = Qf3.PROVIDER_GOOGLE_GEO_UGC_TASKS;
                    break;
                case 286732371:
                    qf3 = Qf3.PROVIDER_GOOGLE_GEOCODING;
                    break;
                case 286732372:
                    qf3 = Qf3.PROVIDER_GOOGLE_SPYGLASS;
                    break;
                case 286732373:
                    qf3 = Qf3.PROVIDER_GOOGLE_PLUS_CODES_AS_ADDRESSES;
                    break;
                case 286732374:
                    qf3 = Qf3.PROVIDER_GOOGLE_GEO_CHANGES;
                    break;
                case 286732375:
                    qf3 = Qf3.PROVIDER_GOOGLE_HUME;
                    break;
                case 286732376:
                    qf3 = Qf3.PROVIDER_GOOGLE_MEGAMIND;
                    break;
                case 286732377:
                    qf3 = Qf3.PROVIDER_GOOGLE_GT_ROADSYNTH;
                    break;
                case 286732378:
                    qf3 = Qf3.PROVIDER_GOOGLE_FIREBOLT;
                    break;
                case 286732384:
                    qf3 = Qf3.PROVIDER_GOOGLE_LOCAL_PLACE_OFFERINGS;
                    break;
                case 286732385:
                    qf3 = Qf3.PROVIDER_GOOGLE_UGC_SERVICES;
                    break;
                case 286732386:
                    qf3 = Qf3.PROVIDER_GOOGLE_GEOALIGN;
                    break;
                case 286732387:
                    qf3 = Qf3.PROVIDER_GOOGLE_GT_COMPOUNDS;
                    break;
                case 286732388:
                    qf3 = Qf3.PROVIDER_GOOGLE_FOOD_ORDERING;
                    break;
                case 286732389:
                    qf3 = Qf3.PROVIDER_GOOGLE_HOTEL_KNOWLEDGE_OPS;
                    break;
                case 286732391:
                    qf3 = Qf3.PROVIDER_GOOGLE_URAW;
                    break;
                case 286732392:
                    qf3 = Qf3.PROVIDER_GOOGLE_FLYEYE;
                    break;
                case 286732393:
                    qf3 = Qf3.PROVIDER_GOOGLE_YOUKE;
                    break;
                case 286732394:
                    qf3 = Qf3.PROVIDER_GOOGLE_GT_ZEPHYR;
                    break;
                case 286732395:
                    qf3 = Qf3.PROVIDER_GOOGLE_USER_SAFETY;
                    break;
                case 286732396:
                    qf3 = Qf3.PROVIDER_GOOGLE_ADDRESS_MAKER;
                    break;
                case 286732397:
                    qf3 = Qf3.PROVIDER_GOOGLE_UGC_PHOTOS;
                    break;
                case 286732398:
                    qf3 = Qf3.PROVIDER_GOOGLE_GT_WINDCHIME;
                    break;
                case 286732399:
                    qf3 = Qf3.PROVIDER_GOOGLE_SNAG_FIXER;
                    break;
                case 286732400:
                    qf3 = Qf3.PROVIDER_GOOGLE_GEO_DEALS;
                    break;
                case 286732401:
                    qf3 = Qf3.PROVIDER_GOOGLE_LOCAL_PLACE_TOPICS;
                    break;
                case 286732402:
                    qf3 = Qf3.PROVIDER_GOOGLE_PROPERTY_INSIGHTS;
                    break;
                case 286732403:
                    qf3 = Qf3.PROVIDER_GOOGLE_GEO_CONSUMER_MERCHANT_EXPERIMENTS;
                    break;
                case 286732404:
                    qf3 = Qf3.PROVIDER_GOOGLE_GEO_PORTKEY;
                    break;
                case 286732405:
                    qf3 = Qf3.PROVIDER_GOOGLE_ROAD_MAPPER;
                    break;
                case 286732406:
                    qf3 = Qf3.PROVIDER_GOOGLE_LOCATION_PLATFORM;
                    break;
                case 286732407:
                    qf3 = Qf3.PROVIDER_GOOGLE_POSTTRIP;
                    break;
                case 286732408:
                    qf3 = Qf3.PROVIDER_GOOGLE_TRAVEL_DESTINATION;
                    break;
                case 286732409:
                    qf3 = Qf3.PROVIDER_GOOGLE_GEO_DATA_UPLOAD;
                    break;
                case 286732410:
                    qf3 = Qf3.PROVIDER_GOOGLE_BIZBUILDER_CLEANUP;
                    break;
                case 286732411:
                    qf3 = Qf3.PROVIDER_GOOGLE_USER;
                    break;
                case 286732412:
                    qf3 = Qf3.PROVIDER_GOOGLE_STATION;
                    break;
                case 286732413:
                    qf3 = Qf3.PROVIDER_GOOGLE_GEO_FOOD;
                    break;
                case 286732414:
                    qf3 = Qf3.PROVIDER_GOOGLE_GEO_AR;
                    break;
                case 286732415:
                    qf3 = Qf3.PROVIDER_GOOGLE_GEO_TEMPORAL;
                    break;
                case 286732416:
                    qf3 = Qf3.PROVIDER_GOOGLE_SERVICES_MARKETPLACE;
                    break;
                case 286732417:
                    qf3 = Qf3.PROVIDER_GOOGLE_IMT_CLEANUP;
                    break;
                case 286732418:
                    qf3 = Qf3.PROVIDER_GOOGLE_GEO_FOOD_MENU;
                    break;
                case 286732419:
                    qf3 = Qf3.PROVIDER_GOOGLE_CARENAV;
                    break;
                case 286732420:
                    qf3 = Qf3.PROVIDER_GOOGLE_DRIVING_FEEDS;
                    break;
                case 286732421:
                    qf3 = Qf3.PROVIDER_GOOGLE_DRIVING_UGC;
                    break;
                case 286732422:
                    qf3 = Qf3.PROVIDER_GOOGLE_POLAR;
                    break;
                case 286732423:
                    qf3 = Qf3.PROVIDER_GOOGLE_TRIWILD;
                    break;
                case 286732424:
                    qf3 = Qf3.PROVIDER_GOOGLE_CROWD_COMPUTE_OPS;
                    break;
                case 286732425:
                    qf3 = Qf3.PROVIDER_GOOGLE_SA_FROM_WEB;
                    break;
                case 286732426:
                    qf3 = Qf3.PROVIDER_GOOGLE_POI_ALIGNMENT;
                    break;
                case 286732427:
                    qf3 = Qf3.PROVIDER_GOOGLE_SA_FROM_HULK;
                    break;
                case 286732428:
                    qf3 = Qf3.PROVIDER_GOOGLE_SERVICES_INTERACTIONS;
                    break;
                case 286732429:
                    qf3 = Qf3.PROVIDER_GOOGLE_ROADS_UGC_EDITOR;
                    break;
                case 286732430:
                    qf3 = Qf3.PROVIDER_GOOGLE_SA_FROM_NG_INFERENCE;
                    break;
                case 286732431:
                    qf3 = Qf3.PROVIDER_GOOGLE_GEO_DRIVING_VIZ;
                    break;
                case 286732432:
                    qf3 = Qf3.PROVIDER_GOOGLE_GEO_TASKING;
                    break;
                case 286732433:
                    qf3 = Qf3.PROVIDER_GOOGLE_CROWDTASK_DATACOMPUTE;
                    break;
                case 286732434:
                    qf3 = Qf3.PROVIDER_GOOGLE_CROWDTASK_TASKADS;
                    break;
                case 286732435:
                    qf3 = Qf3.PROVIDER_GOOGLE_CROWDTASK_TASKMATE;
                    break;
                case 286732436:
                    qf3 = Qf3.PROVIDER_GOOGLE_CROWDTASK_FURBALL;
                    break;
                case 286732437:
                    qf3 = Qf3.PROVIDER_GOOGLE_CROWDTASK_ADAP;
                    break;
                case 286732438:
                    qf3 = Qf3.PROVIDER_GOOGLE_GPAY;
                    break;
                case 286732439:
                    qf3 = Qf3.PROVIDER_GOOGLE_GEO_UGC_TRUSTED_USERS;
                    break;
                case 286732440:
                    qf3 = Qf3.PROVIDER_GOOGLE_THIRD_PARTY_DATA_PRODUCTION;
                    break;
                case 286732441:
                    qf3 = Qf3.PROVIDER_GOOGLE_GEOTRACKER;
                    break;
                case 286732442:
                    qf3 = Qf3.PROVIDER_GOOGLE_LOCAL_LANDMARK_INFERENCE;
                    break;
                case 286732443:
                    qf3 = Qf3.PROVIDER_GOOGLE_GEO_CLOSED_LOOP;
                    break;
                case 286732444:
                    qf3 = Qf3.PROVIDER_GOOGLE_SA_FROM_MERCHANT_POSTS;
                    break;
                case 286732445:
                    qf3 = Qf3.PROVIDER_GOOGLE_CORE_DATA_RIGHTS;
                    break;
                case 286732446:
                    qf3 = Qf3.PROVIDER_GOOGLE_SA_FROM_USER_REVIEWS;
                    break;
                case 286732447:
                    qf3 = Qf3.PROVIDER_GOOGLE_GEO_CONTENT_FIXER;
                    break;
                case 286732448:
                    qf3 = Qf3.PROVIDER_GOOGLE_POLYGON_REFINEMENT;
                    break;
                case 286732449:
                    qf3 = Qf3.PROVIDER_GOOGLE_HANASU;
                    break;
                case 286732450:
                    qf3 = Qf3.PROVIDER_GOOGLE_FULLRIGHTS_GEO_DATA_UPLOAD;
                    break;
                case 286732451:
                    qf3 = Qf3.PROVIDER_GOOGLE_FULLRIGHTS_3P_OUTREACH_UPLOAD;
                    break;
                case 286732452:
                    qf3 = Qf3.PROVIDER_GOOGLE_ATTRIBUTION_3P_OUTREACH_UPLOAD;
                    break;
                case 286732453:
                    qf3 = Qf3.PROVIDER_GOOGLE_SA_FROM_FOOD_MENUS;
                    break;
                case 286732454:
                    qf3 = Qf3.PROVIDER_GOOGLE_GT_CONSISTENCY_EDITS;
                    break;
                case 286732455:
                    qf3 = Qf3.PROVIDER_GOOGLE_SA_QUALITY;
                    break;
                case 286732456:
                    qf3 = Qf3.PROVIDER_GOOGLE_GDCE_CLEANUP;
                    break;
                case 286732457:
                    qf3 = Qf3.PROVIDER_GOOGLE_UGC_QUALITY_CHAINS;
                    break;
                case 286732458:
                    qf3 = Qf3.PROVIDER_GOOGLE_ATTRIBUTES_DISCOVERY;
                    break;
                case 286732459:
                    qf3 = Qf3.PROVIDER_GOOGLE_GEO_LDE;
                    break;
                case 286732460:
                    qf3 = Qf3.PROVIDER_GOOGLE_GEO_SIGNAL_TRACKING;
                    break;
                case 286732461:
                    qf3 = Qf3.PROVIDER_GOOGLE_UGC_AGGREGATION;
                    break;
                case 286732462:
                    qf3 = Qf3.PROVIDER_GOOGLE_3D_BASEMAP;
                    break;
                case 286732463:
                    qf3 = Qf3.PROVIDER_GOOGLE_MAPFACTS_PRIVACY;
                    break;
                case 286732464:
                    qf3 = Qf3.PROVIDER_GOOGLE_GT_ALF;
                    break;
                case 286732465:
                    qf3 = Qf3.PROVIDER_GOOGLE_GT_OPERATOR_PROVENANCE;
                    break;
                case 286732466:
                    qf3 = Qf3.PROVIDER_GOOGLE_LOCAL_SERVICES_ADS;
                    break;
                case 286732467:
                    qf3 = Qf3.PROVIDER_GOOGLE_GT_LANE_AUTOMATION;
                    break;
                case 286732468:
                    qf3 = Qf3.PROVIDER_GOOGLE_GEO_NG_LOCAL;
                    break;
                case 286732469:
                    qf3 = Qf3.PROVIDER_GOOGLE_MAPFACTS_CLEANUP;
                    break;
                case 286732470:
                    qf3 = Qf3.PROVIDER_GOOGLE_THIRD_PARTY_UGC;
                    break;
                case 286732471:
                    qf3 = Qf3.PROVIDER_GOOGLE_GEO_ISSUE_ADMIN;
                    break;
                case 286732472:
                    qf3 = Qf3.PROVIDER_GOOGLE_VACATION_RENTAL_PARTNERS;
                    break;
                case 286732473:
                    qf3 = Qf3.PROVIDER_GOOGLE_FEED_PROCESSOR_ROAD_INCIDENTS;
                    break;
                case 286732480:
                    qf3 = Qf3.PROVIDER_GOOGLE_DYNAMIC_BASEMAP;
                    break;
                case 286732481:
                    qf3 = Qf3.PROVIDER_GOOGLE_LOCAL_SERVICES_ADS_EMEA;
                    break;
                case 286732482:
                    qf3 = Qf3.PROVIDER_GOOGLE_RWJ_INDIA_FOOD;
                    break;
                case 286732483:
                    qf3 = Qf3.PROVIDER_GOOGLE_GTDS;
                    break;
                case 286732484:
                    qf3 = Qf3.PROVIDER_GOOGLE_SCALABLE_JOURNEYS;
                    break;
                case 286785393:
                    qf3 = Qf3.PROVIDER_GOOGLE_MAPMAKER_MOBILE;
                    break;
                case 286785394:
                    qf3 = Qf3.PROVIDER_GOOGLE_MAPMAKER_PANCAKE;
                    break;
                case 286785395:
                    qf3 = Qf3.PROVIDER_GOOGLE_MAPMAKER_V2;
                    break;
                case 286785441:
                    qf3 = Qf3.PROVIDER_GOOGLE_GT_LOCAL_WITH_RIGHTS;
                    break;
                case 286785521:
                    qf3 = Qf3.PROVIDER_GOOGLE_SYNTHETIC_AREAS;
                    break;
                case 286785522:
                    qf3 = Qf3.PROVIDER_GOOGLE_AUTHORITY_PAGE_PHOTOS;
                    break;
                case 286785523:
                    qf3 = Qf3.PROVIDER_GOOGLE_CROSS_STREETS;
                    break;
                case 286785524:
                    qf3 = Qf3.PROVIDER_GOOGLE_CORRIDORS;
                    break;
                case 286785525:
                    qf3 = Qf3.PROVIDER_GOOGLE_BICYCLE_RENTAL;
                    break;
                case 286785526:
                    qf3 = Qf3.PROVIDER_GOOGLE_CONCRETE_URLS;
                    break;
                case 286785527:
                    qf3 = Qf3.PROVIDER_GOOGLE_LEANBACK;
                    break;
                case 286785528:
                    qf3 = Qf3.PROVIDER_GOOGLE_LOCKED_LISTINGS;
                    break;
                case 286785529:
                    qf3 = Qf3.PROVIDER_GOOGLE_MONITORING;
                    break;
                case 286785530:
                    qf3 = Qf3.PROVIDER_GOOGLE_SPROUT;
                    break;
                case 286785531:
                    qf3 = Qf3.PROVIDER_GOOGLE_LOCAL_SEARCH_QUALITY;
                    break;
                case 286785532:
                    qf3 = Qf3.PROVIDER_GOOGLE_GOBY;
                    break;
                case 286785533:
                    qf3 = Qf3.PROVIDER_GOOGLE_PROBLEM_REPORT;
                    break;
                case 286785534:
                    qf3 = Qf3.PROVIDER_GOOGLE_CANDID;
                    break;
                case 286785535:
                    qf3 = Qf3.PROVIDER_GOOGLE_BIZBUILDER;
                    break;
                default:
                    switch (i2) {
                        case 71585:
                            qf3 = Qf3.PROVIDER_NO_NORSK_EIENDOMSINFORMASJON;
                            break;
                        case 71586:
                            qf3 = Qf3.PROVIDER_NO_POSTEN_NORGE_AS;
                            break;
                        default:
                            switch (i2) {
                                case 71601:
                                    qf3 = Qf3.PROVIDER_CH_SWISS_POST;
                                    break;
                                case 71602:
                                    qf3 = Qf3.PROVIDER_CH_SWISSTOPO;
                                    break;
                                case 71603:
                                    qf3 = Qf3.PROVIDER_CH_SWISS_NATIONAL_PARK;
                                    break;
                                default:
                                    switch (i2) {
                                        case 71649:
                                            qf3 = Qf3.PROVIDER_BUNDESAMT_KARTOGRAPHIE_UND_GEODASIE;
                                            break;
                                        case 71650:
                                            qf3 = Qf3.PROVIDER_BUNDESNETZAGENTUR;
                                            break;
                                        default:
                                            switch (i2) {
                                                case 71697:
                                                    qf3 = Qf3.PROVIDER_US_PUBLIC_MUNICIPALITY;
                                                    break;
                                                case 71698:
                                                    qf3 = Qf3.PROVIDER_NZ_PUBLIC_MUNICIPALITY;
                                                    break;
                                                case 71699:
                                                    qf3 = Qf3.PROVIDER_PL_PUBLIC_MUNICIPALITY;
                                                    break;
                                                case 71700:
                                                    qf3 = Qf3.PROVIDER_DE_PUBLIC_MUNICIPALITY;
                                                    break;
                                                case 71701:
                                                    qf3 = Qf3.PROVIDER_PT_PUBLIC_MUNICIPALITY;
                                                    break;
                                                case 71702:
                                                    qf3 = Qf3.PROVIDER_AT_PUBLIC_MUNICIPALITY;
                                                    break;
                                                case 71703:
                                                    qf3 = Qf3.PROVIDER_ES_PUBLIC_MUNICIPALITY;
                                                    break;
                                                case 71704:
                                                    qf3 = Qf3.PROVIDER_AU_PUBLIC_MUNICIPALITY;
                                                    break;
                                                case 71705:
                                                    qf3 = Qf3.PROVIDER_IS_PUBLIC_MUNICIPALITY;
                                                    break;
                                                case 71706:
                                                    qf3 = Qf3.PROVIDER_NL_PUBLIC_MUNICIPALITY;
                                                    break;
                                                case 71707:
                                                    qf3 = Qf3.PROVIDER_BE_PUBLIC_MUNICIPALITY;
                                                    break;
                                                case 71708:
                                                    qf3 = Qf3.PROVIDER_CA_PUBLIC_MUNICIPALITY;
                                                    break;
                                                case 71709:
                                                    qf3 = Qf3.PROVIDER_SE_PUBLIC_MUNICIPALITY;
                                                    break;
                                                case 71710:
                                                    qf3 = Qf3.PROVIDER_UA_PUBLIC_MUNICIPALITY;
                                                    break;
                                                default:
                                                    switch (i2) {
                                                        case 71889:
                                                            qf3 = Qf3.PROVIDER_FR_INSTITUT_GEOGRAPHIQUE_NATIONAL;
                                                            break;
                                                        case 71890:
                                                            qf3 = Qf3.PROVIDER_FR_CADASTRE;
                                                            break;
                                                        default:
                                                            switch (i2) {
                                                                case 71969:
                                                                    qf3 = Qf3.PROVIDER_NL_KADASTER;
                                                                    break;
                                                                case 71970:
                                                                    qf3 = Qf3.PROVIDER_NL_BOARD_OF_TOURISM_AND_CONVENTIONS;
                                                                    break;
                                                                default:
                                                                    switch (i2) {
                                                                        case 72225:
                                                                            qf3 = Qf3.PROVIDER_BE_NATIONAAL_GEOGRAFISCH_INSTITUUT;
                                                                            break;
                                                                        case 72226:
                                                                            qf3 = Qf3.PROVIDER_BE_BRUSSELS_MOBILITY;
                                                                            break;
                                                                        default:
                                                                            switch (i2) {
                                                                                case 72401:
                                                                                    qf3 = Qf3.PROVIDER_FI_NATIONAL_ROAD_ADMINISTRATION;
                                                                                    break;
                                                                                case 72402:
                                                                                    qf3 = Qf3.PROVIDER_FI_NATIONAL_LAND_SURVEY;
                                                                                    break;
                                                                                case 72403:
                                                                                    qf3 = Qf3.PROVIDER_FI_STATISTICS_FINLAND;
                                                                                    break;
                                                                                default:
                                                                                    switch (i2) {
                                                                                        case 72417:
                                                                                            qf3 = Qf3.PROVIDER_GB_ORDNANCE_SURVEY;
                                                                                            break;
                                                                                        case 72418:
                                                                                            qf3 = Qf3.PROVIDER_NATURAL_ENGLAND;
                                                                                            break;
                                                                                        case 72419:
                                                                                            qf3 = Qf3.PROVIDER_WELSH_GOVERNMENT;
                                                                                            break;
                                                                                        case 72420:
                                                                                            qf3 = Qf3.PROVIDER_GB_OFFICE_FOR_NATIONAL_STATISTICS;
                                                                                            break;
                                                                                        default:
                                                                                            switch (i2) {
                                                                                                case 4369:
                                                                                                    qf3 = Qf3.PROVIDER_UNKNOWN;
                                                                                                    break;
                                                                                                case 4370:
                                                                                                    qf3 = Qf3.PROVIDER_NAVTEQ;
                                                                                                    break;
                                                                                                case 4371:
                                                                                                    qf3 = Qf3.PROVIDER_TELE_ATLAS;
                                                                                                    break;
                                                                                                case 4372:
                                                                                                    qf3 = Qf3.PROVIDER_TELCONTAR;
                                                                                                    break;
                                                                                                case 4373:
                                                                                                    qf3 = Qf3.PROVIDER_EUROPA;
                                                                                                    break;
                                                                                                case 4374:
                                                                                                    qf3 = Qf3.PROVIDER_ROYAL_MAIL;
                                                                                                    break;
                                                                                                case 4375:
                                                                                                    qf3 = Qf3.PROVIDER_GOOGLE;
                                                                                                    break;
                                                                                                case 4376:
                                                                                                    qf3 = Qf3.PROVIDER_AUTOMOTIVE_NAVIGATION_DATA;
                                                                                                    break;
                                                                                                case 4377:
                                                                                                    qf3 = Qf3.PROVIDER_MAPDATA_SCIENCES;
                                                                                                    break;
                                                                                                case 4378:
                                                                                                    qf3 = Qf3.PROVIDER_MAPONICS;
                                                                                                    break;
                                                                                                case 4379:
                                                                                                    qf3 = Qf3.PROVIDER_SKI_RESORTS;
                                                                                                    break;
                                                                                                default:
                                                                                                    switch (i2) {
                                                                                                        case 4384:
                                                                                                            qf3 = Qf3.PROVIDER_ZENRIN;
                                                                                                            break;
                                                                                                        case 4385:
                                                                                                            qf3 = Qf3.PROVIDER_SANBORN;
                                                                                                            break;
                                                                                                        case 4386:
                                                                                                            qf3 = Qf3.PROVIDER_URBAN_MAPPING;
                                                                                                            break;
                                                                                                        case 4387:
                                                                                                            qf3 = Qf3.PROVIDER_US_GOVERNMENT;
                                                                                                            break;
                                                                                                        case 4388:
                                                                                                            qf3 = Qf3.PROVIDER_DMTI_SPATIAL;
                                                                                                            break;
                                                                                                        case 4389:
                                                                                                            qf3 = Qf3.PROVIDER_INTERNATIONAL_HYDROGRAPHIC_ORGANIZATION;
                                                                                                            break;
                                                                                                        case 4390:
                                                                                                            qf3 = Qf3.PROVIDER_MAPLINK;
                                                                                                            break;
                                                                                                        case 4391:
                                                                                                            qf3 = Qf3.PROVIDER_KINGWAY;
                                                                                                            break;
                                                                                                        case 4392:
                                                                                                            qf3 = Qf3.PROVIDER_GEOCENTRE;
                                                                                                            break;
                                                                                                        case 4393:
                                                                                                            qf3 = Qf3.PROVIDER_CN_NATIONAL_FOUNDAMENTAL_GIS;
                                                                                                            break;
                                                                                                        default:
                                                                                                            switch (i2) {
                                                                                                                case 4400:
                                                                                                                    qf3 = Qf3.PROVIDER_CN_MAPABC;
                                                                                                                    break;
                                                                                                                case 4401:
                                                                                                                    qf3 = Qf3.PROVIDER_SMITHSONIAN_INSTITUTE;
                                                                                                                    break;
                                                                                                                case 4402:
                                                                                                                    qf3 = Qf3.PROVIDER_TRACKS_FOR_AFRICA;
                                                                                                                    break;
                                                                                                                case 4403:
                                                                                                                    qf3 = Qf3.PROVIDER_PPWK;
                                                                                                                    break;
                                                                                                                case 4404:
                                                                                                                    qf3 = Qf3.PROVIDER_LEADDOG;
                                                                                                                    break;
                                                                                                                case 4405:
                                                                                                                    qf3 = Qf3.PROVIDER_CENTRE_DONNEES_ASTRONOMIQUES_STRASBOURG;
                                                                                                                    break;
                                                                                                                case 4406:
                                                                                                                    qf3 = Qf3.PROVIDER_GISRAEL;
                                                                                                                    break;
                                                                                                                case 4407:
                                                                                                                    qf3 = Qf3.PROVIDER_BASARSOFT;
                                                                                                                    break;
                                                                                                                case 4408:
                                                                                                                    qf3 = Qf3.PROVIDER_MAPINFO;
                                                                                                                    break;
                                                                                                                case 4409:
                                                                                                                    qf3 = Qf3.PROVIDER_MAPIT;
                                                                                                                    break;
                                                                                                                case 4410:
                                                                                                                    qf3 = Qf3.PROVIDER_GEOBASE;
                                                                                                                    break;
                                                                                                                case 4411:
                                                                                                                    qf3 = Qf3.PROVIDER_ORION;
                                                                                                                    break;
                                                                                                                default:
                                                                                                                    switch (i2) {
                                                                                                                        case 4613:
                                                                                                                            qf3 = Qf3.PROVIDER_MURCIA_REGION_GOVERNMENT;
                                                                                                                            break;
                                                                                                                        case 4614:
                                                                                                                            qf3 = Qf3.PROVIDER_CORREIOS;
                                                                                                                            break;
                                                                                                                        case 4615:
                                                                                                                            qf3 = Qf3.PROVIDER_WEST_WORLD_MEDIA;
                                                                                                                            break;
                                                                                                                        case 4616:
                                                                                                                            qf3 = Qf3.PROVIDER_INTERNATIONAL_MAPPING_ASSOCIATION;
                                                                                                                            break;
                                                                                                                        case 4617:
                                                                                                                            qf3 = Qf3.PROVIDER_MEDICARE;
                                                                                                                            break;
                                                                                                                        case 4618:
                                                                                                                            qf3 = Qf3.PROVIDER_POLARIS;
                                                                                                                            break;
                                                                                                                        case 4619:
                                                                                                                            qf3 = Qf3.PROVIDER_TW_GOVERNMENT;
                                                                                                                            break;
                                                                                                                        case 4620:
                                                                                                                            qf3 = Qf3.PROVIDER_NORDECA;
                                                                                                                            break;
                                                                                                                        case 4621:
                                                                                                                            qf3 = Qf3.PROVIDER_AFRIMAPPING;
                                                                                                                            break;
                                                                                                                        case 4622:
                                                                                                                            qf3 = Qf3.PROVIDER_OVERDRIVE;
                                                                                                                            break;
                                                                                                                        case 4623:
                                                                                                                            qf3 = Qf3.PROVIDER_PROVIDER_NETWORK_DIRECTORIES;
                                                                                                                            break;
                                                                                                                        case 4624:
                                                                                                                            qf3 = Qf3.PROVIDER_BR_MINISTERIO_DA_SAUDE;
                                                                                                                            break;
                                                                                                                        case 4625:
                                                                                                                            qf3 = Qf3.PROVIDER_DIGITAL_EGYPT;
                                                                                                                            break;
                                                                                                                        case 4626:
                                                                                                                            qf3 = Qf3.PROVIDER_INRIX;
                                                                                                                            break;
                                                                                                                        case 4627:
                                                                                                                            qf3 = Qf3.PROVIDER_ARPINDO;
                                                                                                                            break;
                                                                                                                        case 4628:
                                                                                                                            qf3 = Qf3.PROVIDER_IT_GOVERNMENT;
                                                                                                                            break;
                                                                                                                        case 4629:
                                                                                                                            qf3 = Qf3.PROVIDER_EAST_END_GROUP;
                                                                                                                            break;
                                                                                                                        case 4630:
                                                                                                                            qf3 = Qf3.PROVIDER_INGEOLAN;
                                                                                                                            break;
                                                                                                                        case 4631:
                                                                                                                            qf3 = Qf3.PROVIDER_SEMACONNECT;
                                                                                                                            break;
                                                                                                                        case 4632:
                                                                                                                            qf3 = Qf3.PROVIDER_BLINK;
                                                                                                                            break;
                                                                                                                        case 4633:
                                                                                                                            qf3 = Qf3.PROVIDER_EVGO;
                                                                                                                            break;
                                                                                                                        case 4634:
                                                                                                                            qf3 = Qf3.PROVIDER_CHARGEPOINT;
                                                                                                                            break;
                                                                                                                        case 4635:
                                                                                                                            qf3 = Qf3.PROVIDER_TPL_TRAKKER;
                                                                                                                            break;
                                                                                                                        case 4636:
                                                                                                                            qf3 = Qf3.PROVIDER_OI;
                                                                                                                            break;
                                                                                                                        case 4637:
                                                                                                                            qf3 = Qf3.PROVIDER_MAPARADAR;
                                                                                                                            break;
                                                                                                                        case 4638:
                                                                                                                            qf3 = Qf3.PROVIDER_SINGAPORE_POST;
                                                                                                                            break;
                                                                                                                        case 4639:
                                                                                                                            qf3 = Qf3.PROVIDER_CHARGEMASTER;
                                                                                                                            break;
                                                                                                                        case 4640:
                                                                                                                            qf3 = Qf3.PROVIDER_TESLA;
                                                                                                                            break;
                                                                                                                        case 4641:
                                                                                                                            qf3 = Qf3.PROVIDER_VISICOM;
                                                                                                                            break;
                                                                                                                        case 4642:
                                                                                                                            qf3 = Qf3.PROVIDER_GEOLYSIS;
                                                                                                                            break;
                                                                                                                        case 4643:
                                                                                                                            qf3 = Qf3.PROVIDER_ZEPHEIRA;
                                                                                                                            break;
                                                                                                                        case 4644:
                                                                                                                            qf3 = Qf3.PROVIDER_HUBJECT;
                                                                                                                            break;
                                                                                                                        case 4645:
                                                                                                                            qf3 = Qf3.PROVIDER_PODPOINT;
                                                                                                                            break;
                                                                                                                        case 4646:
                                                                                                                            qf3 = Qf3.PROVIDER_CHARGEFOX;
                                                                                                                            break;
                                                                                                                        case 4647:
                                                                                                                            qf3 = Qf3.PROVIDER_KR_GOVERNMENT;
                                                                                                                            break;
                                                                                                                        case 4648:
                                                                                                                            qf3 = Qf3.PROVIDER_CRITCHLOW;
                                                                                                                            break;
                                                                                                                        case 4649:
                                                                                                                            qf3 = Qf3.PROVIDER_EIFRIG;
                                                                                                                            break;
                                                                                                                        case 4650:
                                                                                                                            qf3 = Qf3.PROVIDER_GIREVE;
                                                                                                                            break;
                                                                                                                        case 4651:
                                                                                                                            qf3 = Qf3.PROVIDER_CN_NAVINFO;
                                                                                                                            break;
                                                                                                                        case 4652:
                                                                                                                            qf3 = Qf3.PROVIDER_JAPAN_CHARGE_NETWORK;
                                                                                                                            break;
                                                                                                                        case 4653:
                                                                                                                            qf3 = Qf3.PROVIDER_NOBIL;
                                                                                                                            break;
                                                                                                                        case 4654:
                                                                                                                            qf3 = Qf3.PROVIDER_INDIA_BANKS;
                                                                                                                            break;
                                                                                                                        case 4655:
                                                                                                                            qf3 = Qf3.PROVIDER_INDONESIA_ELECTION_KPU;
                                                                                                                            break;
                                                                                                                        case 4656:
                                                                                                                            qf3 = Qf3.PROVIDER_CAREERS360;
                                                                                                                            break;
                                                                                                                        case 4657:
                                                                                                                            qf3 = Qf3.PROVIDER_SOURCE_LONDON;
                                                                                                                            break;
                                                                                                                        case 4658:
                                                                                                                            qf3 = Qf3.PROVIDER_EVBOX;
                                                                                                                            break;
                                                                                                                        case 4659:
                                                                                                                            qf3 = Qf3.PROVIDER_JP_GOVERNMENT;
                                                                                                                            break;
                                                                                                                        case 4660:
                                                                                                                            qf3 = Qf3.PROVIDER_YUMYUM;
                                                                                                                            break;
                                                                                                                        case 4661:
                                                                                                                            qf3 = Qf3.PROVIDER_HWW_AUSTRALIA;
                                                                                                                            break;
                                                                                                                        case 4662:
                                                                                                                            qf3 = Qf3.PROVIDER_CINERGY;
                                                                                                                            break;
                                                                                                                        case 4663:
                                                                                                                            qf3 = Qf3.PROVIDER_MTIME;
                                                                                                                            break;
                                                                                                                        case 4664:
                                                                                                                            qf3 = Qf3.PROVIDER_KULTUNAUT;
                                                                                                                            break;
                                                                                                                        case 4665:
                                                                                                                            qf3 = Qf3.PROVIDER_BLITZ;
                                                                                                                            break;
                                                                                                                        case 4666:
                                                                                                                            qf3 = Qf3.PROVIDER_PIA;
                                                                                                                            break;
                                                                                                                        case 4667:
                                                                                                                            qf3 = Qf3.PROVIDER_INTERPARK;
                                                                                                                            break;
                                                                                                                        case 4668:
                                                                                                                            qf3 = Qf3.PROVIDER_CINEMA_ONLINE;
                                                                                                                            break;
                                                                                                                        case 4669:
                                                                                                                            qf3 = Qf3.PROVIDER_BELBIOS;
                                                                                                                            break;
                                                                                                                        case 4670:
                                                                                                                            qf3 = Qf3.PROVIDER_MOVIESEER;
                                                                                                                            break;
                                                                                                                        case 4671:
                                                                                                                            qf3 = Qf3.PROVIDER_SODAMEDYA;
                                                                                                                            break;
                                                                                                                        case 4672:
                                                                                                                            qf3 = Qf3.PROVIDER_ATMOVIES;
                                                                                                                            break;
                                                                                                                        case 4673:
                                                                                                                            qf3 = Qf3.PROVIDER_HOTELBEDS;
                                                                                                                            break;
                                                                                                                        case 4674:
                                                                                                                            qf3 = Qf3.PROVIDER_VERICRED;
                                                                                                                            break;
                                                                                                                        case 4675:
                                                                                                                            qf3 = Qf3.PROVIDER_CIRRANTIC;
                                                                                                                            break;
                                                                                                                        case 4676:
                                                                                                                            qf3 = Qf3.PROVIDER_GOGO_LABS;
                                                                                                                            break;
                                                                                                                        case 4677:
                                                                                                                            qf3 = Qf3.PROVIDER_ELECTRIFY_AMERICA;
                                                                                                                            break;
                                                                                                                        case 4678:
                                                                                                                            qf3 = Qf3.PROVIDER_CMS_MPPUF;
                                                                                                                            break;
                                                                                                                        case 4679:
                                                                                                                            qf3 = Qf3.PROVIDER_DIGIROAD;
                                                                                                                            break;
                                                                                                                        case 4680:
                                                                                                                            qf3 = Qf3.PROVIDER_KONTEX_GEOMATICS;
                                                                                                                            break;
                                                                                                                        case 4681:
                                                                                                                            qf3 = Qf3.PROVIDER_NZ_GOVERNMENT;
                                                                                                                            break;
                                                                                                                        case 4682:
                                                                                                                            qf3 = Qf3.PROVIDER_FASTNED;
                                                                                                                            break;
                                                                                                                        case 4683:
                                                                                                                            qf3 = Qf3.PROVIDER_DESTINY_CS;
                                                                                                                            break;
                                                                                                                        case 4684:
                                                                                                                            qf3 = Qf3.PROVIDER_IONITY;
                                                                                                                            break;
                                                                                                                        case 4685:
                                                                                                                            qf3 = Qf3.PROVIDER_EV_CONNECT;
                                                                                                                            break;
                                                                                                                        case 4686:
                                                                                                                            qf3 = Qf3.PROVIDER_PANPAGES;
                                                                                                                            break;
                                                                                                                        case 4687:
                                                                                                                            qf3 = Qf3.PROVIDER_ETECNIC;
                                                                                                                            break;
                                                                                                                        case 4688:
                                                                                                                            qf3 = Qf3.PROVIDER_VOLTA;
                                                                                                                            break;
                                                                                                                        case 4689:
                                                                                                                            qf3 = Qf3.PROVIDER_NISSAN_MEXICO;
                                                                                                                            break;
                                                                                                                        case 4690:
                                                                                                                            qf3 = Qf3.PROVIDER_BMW_GROUP_LATIN_AMERICA;
                                                                                                                            break;
                                                                                                                        case 4691:
                                                                                                                            qf3 = Qf3.PROVIDER_FEDERAL_ELECTRICITY_COMMISSION_MEXICO;
                                                                                                                            break;
                                                                                                                        case 4692:
                                                                                                                            qf3 = Qf3.PROVIDER_VOLVO_CARS_BRASIL;
                                                                                                                            break;
                                                                                                                        case 4693:
                                                                                                                            qf3 = Qf3.PROVIDER_CHARGE_AND_PARKING;
                                                                                                                            break;
                                                                                                                        case 4694:
                                                                                                                            qf3 = Qf3.PROVIDER_DEDUCE_TECHNOLOGIES;
                                                                                                                            break;
                                                                                                                        case 4695:
                                                                                                                            qf3 = Qf3.PROVIDER_SK_TELECOM;
                                                                                                                            break;
                                                                                                                        case 4696:
                                                                                                                            qf3 = Qf3.PROVIDER_ECO_MOVEMENT;
                                                                                                                            break;
                                                                                                                        case 4697:
                                                                                                                            qf3 = Qf3.PROVIDER_GOOGLE_GMS;
                                                                                                                            break;
                                                                                                                        case 4698:
                                                                                                                            qf3 = Qf3.PROVIDER_EASYWAY;
                                                                                                                            break;
                                                                                                                        case 4699:
                                                                                                                            qf3 = Qf3.PROVIDER_PHYSICIAN_COMPARE;
                                                                                                                            break;
                                                                                                                        case 4700:
                                                                                                                            qf3 = Qf3.PROVIDER_HOSPITAL_COMPARE;
                                                                                                                            break;
                                                                                                                        case 4701:
                                                                                                                            qf3 = Qf3.PROVIDER_ENDOLLA_BARCELONA;
                                                                                                                            break;
                                                                                                                        case 4702:
                                                                                                                            qf3 = Qf3.PROVIDER_BE_CHARGE;
                                                                                                                            break;
                                                                                                                        case 4703:
                                                                                                                            qf3 = Qf3.PROVIDER_ONE_NETWORK;
                                                                                                                            break;
                                                                                                                        case 4704:
                                                                                                                            qf3 = Qf3.PROVIDER_CARENAV_DUPLEX;
                                                                                                                            break;
                                                                                                                        case 4705:
                                                                                                                            qf3 = Qf3.PROVIDER_CARENAV_POI;
                                                                                                                            break;
                                                                                                                        case 4706:
                                                                                                                            qf3 = Qf3.PROVIDER_IN_GOVERNMENT;
                                                                                                                            break;
                                                                                                                        case 4707:
                                                                                                                            qf3 = Qf3.PROVIDER_E_ON;
                                                                                                                            break;
                                                                                                                        case 4708:
                                                                                                                            qf3 = Qf3.PROVIDER_ELECTRIFY_CANADA;
                                                                                                                            break;
                                                                                                                        case 4709:
                                                                                                                            qf3 = Qf3.PROVIDER_GRIDCARS;
                                                                                                                            break;
                                                                                                                        case 4710:
                                                                                                                            qf3 = Qf3.PROVIDER_DRIVECO;
                                                                                                                            break;
                                                                                                                        case 4711:
                                                                                                                            qf3 = Qf3.PROVIDER_GREEN_ACTION_STUDIOS;
                                                                                                                            break;
                                                                                                                        case 4712:
                                                                                                                            qf3 = Qf3.PROVIDER_GREEN_ACTION_STUDIO;
                                                                                                                            break;
                                                                                                                        case 4713:
                                                                                                                            qf3 = Qf3.PROVIDER_EVINY;
                                                                                                                            break;
                                                                                                                        case 4714:
                                                                                                                            qf3 = Qf3.PROVIDER_MASTERCARD;
                                                                                                                            break;
                                                                                                                        case 4715:
                                                                                                                            qf3 = Qf3.PROVIDER_VATTENFALL;
                                                                                                                            break;
                                                                                                                        case 4716:
                                                                                                                            qf3 = Qf3.PROVIDER_VIETGIS;
                                                                                                                            break;
                                                                                                                        case 4717:
                                                                                                                            qf3 = Qf3.PROVIDER_UNITE;
                                                                                                                            break;
                                                                                                                        case 4718:
                                                                                                                            qf3 = Qf3.PROVIDER_NEOGY;
                                                                                                                            break;
                                                                                                                        case 4719:
                                                                                                                            qf3 = Qf3.PROVIDER_AMPUP;
                                                                                                                            break;
                                                                                                                        case 4720:
                                                                                                                            qf3 = Qf3.PROVIDER_LOOP;
                                                                                                                            break;
                                                                                                                        case 4721:
                                                                                                                            qf3 = Qf3.PROVIDER_ELECTRIC_ERA;
                                                                                                                            break;
                                                                                                                        case 4722:
                                                                                                                            qf3 = Qf3.PROVIDER_FLO;
                                                                                                                            break;
                                                                                                                        case 4723:
                                                                                                                            qf3 = Qf3.PROVIDER_DIGITAL_CHARGING_SOLUTIONS;
                                                                                                                            break;
                                                                                                                        case 4724:
                                                                                                                            qf3 = Qf3.PROVIDER_ELECTRIC_PE;
                                                                                                                            break;
                                                                                                                        case 4725:
                                                                                                                            qf3 = Qf3.PROVIDER_PLUGSURFING;
                                                                                                                            break;
                                                                                                                        case 4726:
                                                                                                                            qf3 = Qf3.PROVIDER_ATHER;
                                                                                                                            break;
                                                                                                                        case 4727:
                                                                                                                            qf3 = Qf3.PROVIDER_KAZAM;
                                                                                                                            break;
                                                                                                                        default:
                                                                                                                            switch (i2) {
                                                                                                                                case 69937:
                                                                                                                                    qf3 = Qf3.PROVIDER_TELE_ATLAS_MULTINET;
                                                                                                                                    break;
                                                                                                                                case 69938:
                                                                                                                                    qf3 = Qf3.PROVIDER_TELE_ATLAS_CODEPOINT;
                                                                                                                                    break;
                                                                                                                                case 69939:
                                                                                                                                    qf3 = Qf3.PROVIDER_TELE_ATLAS_GEOPOST;
                                                                                                                                    break;
                                                                                                                                case 69940:
                                                                                                                                    qf3 = Qf3.PROVIDER_TELE_ATLAS_DATAGEO;
                                                                                                                                    break;
                                                                                                                                case 69941:
                                                                                                                                    qf3 = Qf3.PROVIDER_TELE_ATLAS_ADDRESS_POINTS;
                                                                                                                                    break;
                                                                                                                                default:
                                                                                                                                    switch (i2) {
                                                                                                                                        case 70001:
                                                                                                                                            qf3 = Qf3.PROVIDER_GOOGLE_HAND_EDIT;
                                                                                                                                            break;
                                                                                                                                        case 70002:
                                                                                                                                            qf3 = Qf3.PROVIDER_GOOGLE_BORDERS;
                                                                                                                                            break;
                                                                                                                                        case 70003:
                                                                                                                                            qf3 = Qf3.PROVIDER_GOOGLE_SUBRANGE;
                                                                                                                                            break;
                                                                                                                                        case 70004:
                                                                                                                                            qf3 = Qf3.PROVIDER_GOOGLE_LOCALSEARCH;
                                                                                                                                            break;
                                                                                                                                        case 70005:
                                                                                                                                            qf3 = Qf3.PROVIDER_GOOGLE_TRANSIT;
                                                                                                                                            break;
                                                                                                                                        case 70006:
                                                                                                                                            qf3 = Qf3.PROVIDER_GOOGLE_GEOWIKI;
                                                                                                                                            break;
                                                                                                                                        case 70007:
                                                                                                                                            qf3 = Qf3.PROVIDER_GOOGLE_CHINA_LOCAL_TEAM;
                                                                                                                                            break;
                                                                                                                                        case 70008:
                                                                                                                                            qf3 = Qf3.PROVIDER_GOOGLE_SYNTHESIZED;
                                                                                                                                            break;
                                                                                                                                        case 70009:
                                                                                                                                            qf3 = Qf3.PROVIDER_GOOGLE_INTERNAL_TEST;
                                                                                                                                            break;
                                                                                                                                        case 70010:
                                                                                                                                            qf3 = Qf3.PROVIDER_GOOGLE_DISPUTED_AREAS;
                                                                                                                                            break;
                                                                                                                                        case 70011:
                                                                                                                                            qf3 = Qf3.PROVIDER_GOOGLE_3DWAREHOUSE;
                                                                                                                                            break;
                                                                                                                                        case 70012:
                                                                                                                                            qf3 = Qf3.PROVIDER_GOOGLE_GROUNDS_BUILDER;
                                                                                                                                            break;
                                                                                                                                        case 70013:
                                                                                                                                            qf3 = Qf3.PROVIDER_GOOGLE_SESAME;
                                                                                                                                            break;
                                                                                                                                        case 70014:
                                                                                                                                            qf3 = Qf3.PROVIDER_GOOGLE_GT;
                                                                                                                                            break;
                                                                                                                                        default:
                                                                                                                                            switch (i2) {
                                                                                                                                                case 70193:
                                                                                                                                                    qf3 = Qf3.PROVIDER_US_CENSUS;
                                                                                                                                                    break;
                                                                                                                                                case 70194:
                                                                                                                                                    qf3 = Qf3.PROVIDER_US_POSTAL_SERVICE;
                                                                                                                                                    break;
                                                                                                                                                case 70195:
                                                                                                                                                    qf3 = Qf3.PROVIDER_US_GEOLOGICAL_SURVEY;
                                                                                                                                                    break;
                                                                                                                                                case 70196:
                                                                                                                                                    qf3 = Qf3.PROVIDER_US_NATIONAL_GEOSPATIAL_INTELLIGENCE_AGENCY;
                                                                                                                                                    break;
                                                                                                                                                case 70197:
                                                                                                                                                    qf3 = Qf3.PROVIDER_US_SSIBL;
                                                                                                                                                    break;
                                                                                                                                                case 70198:
                                                                                                                                                    qf3 = Qf3.PROVIDER_US_BUREAU_OF_TRANSPORTATION_STATISTICS;
                                                                                                                                                    break;
                                                                                                                                                case 70199:
                                                                                                                                                    qf3 = Qf3.PROVIDER_US_NATIONAL_OCEANIC_AND_ATMOSPHERIC_ADMINISTRATION;
                                                                                                                                                    break;
                                                                                                                                                case 70200:
                                                                                                                                                    qf3 = Qf3.PROVIDER_US_POLAR_GEOSPATIAL_CENTER;
                                                                                                                                                    break;
                                                                                                                                                case 70201:
                                                                                                                                                    qf3 = Qf3.PROVIDER_US_DEPARTMENT_OF_AGRICULTURE;
                                                                                                                                                    break;
                                                                                                                                                case 70202:
                                                                                                                                                    qf3 = Qf3.PROVIDER_US_NPI_REGISTRY;
                                                                                                                                                    break;
                                                                                                                                                case 70203:
                                                                                                                                                    qf3 = Qf3.PROVIDER_US_BUREAU_OF_INDIAN_AFFAIRS;
                                                                                                                                                    break;
                                                                                                                                                default:
                                                                                                                                                    switch (i2) {
                                                                                                                                                        case 71185:
                                                                                                                                                            qf3 = Qf3.PROVIDER_MX_NATIONAL_INSTITUTE_STATISTICS_GEOGRAPHY;
                                                                                                                                                            break;
                                                                                                                                                        case 71186:
                                                                                                                                                            qf3 = Qf3.PROVIDER_MX_SERVICIO_POSTAL_MEXICANO;
                                                                                                                                                            break;
                                                                                                                                                        default:
                                                                                                                                                            switch (i2) {
                                                                                                                                                                case 71569:
                                                                                                                                                                    qf3 = Qf3.PROVIDER_AT_BUNDESAMT_FUR_EICH_UND_VERMESSUNGSWESEN;
                                                                                                                                                                    break;
                                                                                                                                                                case 71570:
                                                                                                                                                                    qf3 = Qf3.PROVIDER_AT_NATIONAL_TOURIST_OFFICE;
                                                                                                                                                                    break;
                                                                                                                                                                case 71571:
                                                                                                                                                                    qf3 = Qf3.PROVIDER_AT_AUSTRIA_POST;
                                                                                                                                                                    break;
                                                                                                                                                                default:
                                                                                                                                                                    qf3 = null;
                                                                                                                                                                    break;
                                                                                                                                                            }
                                                                                                                                                            break;
                                                                                                                                                    }
                                                                                                                                                    break;
                                                                                                                                            }
                                                                                                                                            break;
                                                                                                                                    }
                                                                                                                                    break;
                                                                                                                            }
                                                                                                                            break;
                                                                                                                    }
                                                                                                                    break;
                                                                                                            }
                                                                                                            break;
                                                                                                    }
                                                                                                    break;
                                                                                            }
                                                                                            break;
                                                                                    }
                                                                                    break;
                                                                            }
                                                                            break;
                                                                    }
                                                                    break;
                                                            }
                                                            break;
                                                    }
                                                    break;
                                            }
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            qf3 = Qf3.PROVIDER_ANY;
        }
        return qf3 != null;
    }

    /* JADX WARN: Code duplicated, block: B:243:0x0182 A[FALL_THROUGH, ORIG_RETURN, RETURN] */
    @Override // defpackage.InterfaceC3533d43
    public final boolean a(int i2) {
        switch (this.a) {
            case 0:
                if (i2 != 129 && i2 != 161 && i2 != 209 && i2 != 2705 && i2 != 20753 && i2 != 20769 && i2 != 215 && i2 != 216 && i2 != 1297 && i2 != 1298) {
                    switch (i2) {
                        default:
                            switch (i2) {
                                default:
                                    switch (i2) {
                                        default:
                                            switch (i2) {
                                                default:
                                                    switch (i2) {
                                                        case 211:
                                                        case 212:
                                                        case 213:
                                                            break;
                                                        default:
                                                            return false;
                                                    }
                                                case 163:
                                                case 164:
                                                case 165:
                                                case 166:
                                                case 167:
                                                case 168:
                                                case 169:
                                                    return true;
                                            }
                                        case 81:
                                        case 82:
                                        case 83:
                                        case 84:
                                        case 85:
                                            return true;
                                    }
                                case 9:
                                case 10:
                                case 11:
                                case 12:
                                    return true;
                            }
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                            return true;
                    }
                }
                return true;
            case 1:
                return i2 == 0 || i2 == 1 || i2 == 2;
            case 2:
                return i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4;
            case 3:
                return i2 == 0 || i2 == 1 || i2 == 2;
            case 4:
                return i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4;
            case 5:
                return AbstractC4773hh3.h(i2) != 0;
            case 6:
                return AbstractC5575kh3.e(i2) != 0;
            case 7:
                return i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4;
            case 8:
                return i2 == 0 || i2 == 1;
            case 9:
                switch (i2) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                        return true;
                    default:
                        return false;
                }
            case 10:
                return i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3;
            case 11:
                switch (i2) {
                    case TYPE_SINT32_VALUE:
                    case TYPE_SINT64_VALUE:
                    case 21:
                    case 22:
                    case 23:
                    case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                        return true;
                    case Base64.Encoder.LINE_GROUPS /* 19 */:
                    case 20:
                    default:
                        return false;
                }
            case 12:
                switch (i2) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                        return true;
                    default:
                        return false;
                }
            case TYPE_UINT32_VALUE:
                return i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3;
            case TYPE_ENUM_VALUE:
                return i2 == 0 || i2 == 1 || i2 == 2;
            case TYPE_SFIXED32_VALUE:
                return i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3;
            case 16:
                return i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3;
            case TYPE_SINT32_VALUE:
                return i2 == 0 || i2 == 1 || i2 == 2;
            case TYPE_SINT64_VALUE:
                return i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return i2 == 0 || i2 == 1;
            case 20:
                return i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3;
            case 21:
                return i2 == 0 || i2 == 1 || i2 == 2;
            case 22:
                return i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4;
            case 23:
                return i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3;
            case 25:
                return i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4 || i2 == 8 || i2 == 16 || i2 == 32 || i2 == 64 || i2 == 128;
            case 26:
                return b(i2);
            default:
                return i2 == 0 || i2 == 1 || i2 == 2;
        }
    }
}
