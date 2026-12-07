-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Dec 07, 2026 at 06:38 AM
-- Server version: 10.6.7-MariaDB
-- PHP Version: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `sitandi`
--

-- --------------------------------------------------------

--
-- Table structure for table `activity_log`
--

CREATE TABLE `activity_log` (
  `id` bigint(20) NOT NULL,
  `aksi` varchar(50) NOT NULL,
  `created_at` datetime(6) NOT NULL,
  `deskripsi` varchar(500) DEFAULT NULL,
  `ip_address` varchar(50) DEFAULT NULL,
  `pengguna_id` bigint(20) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Dumping data for table `activity_log`
--

INSERT INTO `activity_log` (`id`, `aksi`, `created_at`, `deskripsi`, `ip_address`, `pengguna_id`) VALUES
(59, 'LOGIN_BERHASIL', '2026-12-07 03:39:23.000000', 'Login berhasil via form', '0:0:0:0:0:0:0:1', 1),
(60, 'LOGIN_BERHASIL', '2026-12-07 04:48:48.000000', 'Login berhasil via form', '0:0:0:0:0:0:0:1', 1),
(62, 'LOGIN_BERHASIL', '2026-12-07 04:54:03.000000', 'Login berhasil via form', '0:0:0:0:0:0:0:1', 1),
(64, 'LOGIN_BERHASIL', '2026-12-07 05:15:52.000000', 'Login berhasil via form', '0:0:0:0:0:0:0:1', 1),
(66, 'LOGIN_BERHASIL', '2026-12-07 05:18:26.000000', 'Login berhasil via form', '0:0:0:0:0:0:0:1', 1),
(67, 'LOGIN_BERHASIL', '2026-12-07 05:18:27.000000', 'Login berhasil via form', '0:0:0:0:0:0:0:1', 1),
(68, 'LOGIN_BERHASIL', '2026-12-07 05:18:35.000000', 'Login berhasil via form', '0:0:0:0:0:0:0:1', 1),
(69, 'LOGIN_BERHASIL', '2026-12-07 05:24:23.000000', 'Login berhasil via form', '0:0:0:0:0:0:0:1', 11),
(70, 'LOGIN_BERHASIL', '2026-12-07 06:11:39.000000', 'Login berhasil via form', '0:0:0:0:0:0:0:1', 1),
(71, 'LOGIN_BERHASIL', '2026-12-07 06:14:16.000000', 'Login berhasil via form', '0:0:0:0:0:0:0:1', 11),
(72, 'LOGIN_GAGAL', '2026-12-07 06:18:38.000000', 'Login gagal untuk username \'admin\': Username atau password salah', '0:0:0:0:0:0:0:1', NULL),
(73, 'LOGIN_BERHASIL', '2026-12-07 06:20:33.000000', 'Login berhasil via form', '0:0:0:0:0:0:0:1', 1),
(75, 'LOGIN_BERHASIL', '2026-12-07 06:31:06.000000', 'Login berhasil via form', '0:0:0:0:0:0:0:1', 1),
(76, 'LOGIN_BERHASIL', '2026-12-07 06:37:08.000000', 'Login berhasil via form', '0:0:0:0:0:0:0:1', 11),
(77, 'LOGIN_BERHASIL', '2026-12-07 06:46:37.000000', 'Login berhasil via form', '0:0:0:0:0:0:0:1', 11),
(78, 'LOGIN_BERHASIL', '2026-12-07 06:54:14.000000', 'Login berhasil via form', '0:0:0:0:0:0:0:1', 1),
(79, 'LOGIN_BERHASIL', '2026-12-07 06:55:45.000000', 'Login berhasil via form', '0:0:0:0:0:0:0:1', 11),
(80, 'LOGIN_BERHASIL', '2026-12-07 12:00:34.000000', 'Login berhasil via form', '0:0:0:0:0:0:0:1', 11),
(81, 'LOGIN_GAGAL', '2026-12-07 12:01:33.000000', 'Login gagal untuk username \'adminadmin123\': Username atau password salah', '0:0:0:0:0:0:0:1', NULL),
(82, 'LOGIN_BERHASIL', '2026-12-07 12:02:15.000000', 'Login berhasil via form', '0:0:0:0:0:0:0:1', 1),
(83, 'LOGIN_BERHASIL', '2026-12-07 12:23:28.000000', 'Login berhasil via form', '0:0:0:0:0:0:0:1', 1);

-- --------------------------------------------------------

--
-- Table structure for table `bidang`
--

CREATE TABLE `bidang` (
  `id` bigint(20) NOT NULL,
  `nama_bidang` varchar(255) NOT NULL,
  `opd_id` bigint(20) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- --------------------------------------------------------

--
-- Table structure for table `jabatan_struktur`
--

CREATE TABLE `jabatan_struktur` (
  `id` bigint(20) NOT NULL,
  `jabatan` enum('ANGGOTA','BENDAHARA','KETUA','SEKRETARIS') NOT NULL,
  `nama_dummy` varchar(255) NOT NULL,
  `username` varchar(100) NOT NULL,
  `bidang_id` bigint(20) NOT NULL,
  `email` varchar(100) NOT NULL,
  `nip` varchar(18) NOT NULL,
  `no_hp` varchar(20) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- --------------------------------------------------------

--
-- Table structure for table `opd`
--

CREATE TABLE `opd` (
  `id` bigint(20) NOT NULL,
  `kode_opd` varchar(50) DEFAULT NULL,
  `nama_opd` varchar(255) NOT NULL,
  `wilayah_id` bigint(20) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Dumping data for table `opd`
--

INSERT INTO `opd` (`id`, `kode_opd`, `nama_opd`, `wilayah_id`) VALUES
(495, 'RESTORE_TNDE_01', 'Sekretariat Daerah', 1),
(496, 'RESTORE_TNDE_02', 'RSUD dr. Soetomo Surabaya', 1),
(497, 'RESTORE_TNDE_03', 'Dinas Komunikasi Dan Informatika Prov. Jatim', 1),
(498, 'RESTORE_TNDE_04', 'Dinas Energi Dan Sumber Daya Mineral Prov. Jatim', 1),
(499, 'RESTORE_TNDE_05', 'Badan Kepegawaian Daerah', 1),
(500, 'RESTORE_TNDE_06', 'Dinas Kesehatan Provinsi Jawa Timur', 1),
(501, 'RESTORE_TNDE_07', 'Dinas Tenaga Kerja dan Transmigrasi Prov. Jatim', 1),
(502, 'RESTORE_TNDE_08', 'Dinas Lingkungan Hidup Prov. Jatim', 1),
(503, 'RESTORE_TNDE_09', 'Dinas Perhubungan Provinsi Jawa Timur', 1),
(504, 'RESTORE_TNDE_10', 'Dinas Pertanian dan Ketahanan Pangan Prov. Jatim', 1),
(505, 'RESTORE_TNDE_11', 'Dinas Koperasi Dan Usaha Mikro Kecil Dan Menengah Provinsi Jawa Timur', 1),
(506, 'RESTORE_TNDE_12', 'Inspektorat', 1),
(507, 'RESTORE_TNDE_13', 'Dinas Sosial Provinsi Jawa Timur', 1),
(508, 'RESTORE_TNDE_14', 'Dinas Perumahan Rakyat, Kawasan Permukiman Dan Cipta Karya Provinsi Jawa Timur', 1),
(509, 'RESTORE_TNDE_15', 'Rumah Sakit Jiwa Menur Surabaya', 1),
(510, 'RESTORE_TNDE_16', 'Rumah Sakit Umum Daerah Husada Prima', 1),
(511, 'RESTORE_TNDE_17', 'Dinas Kehutanan Prov. Jatim', 1),
(512, 'RESTORE_TNDE_18', 'Biro Umum', 1),
(513, 'RESTORE_TNDE_19', 'Dinas Kepemudaan Dan Olahraga Prov. Jatim', 1),
(514, 'RESTORE_TNDE_20', 'Rumah Sakit Umum Daerah Daha Husada Kediri', 1),
(515, 'RESTORE_TNDE_21', 'Rumah Sakit Mata Masyarakat Jawa Timur', 1),
(516, 'RESTORE_TNDE_22', 'Dinas Penanaman Modal dan Pelayanan Terpadu Satu Pintu', 1),
(517, 'RESTORE_TNDE_23', 'Dinas Kelautan Dan Perikanan Prov. Jatim', 1),
(518, 'RESTORE_TNDE_24', 'Dinas Pemberdayaan Perempuan, Perlindungan Anak dan Kependudukan Provinsi Jawa Timur', 1),
(519, 'RESTORE_TNDE_25', 'RSUD Haji Surabaya', 1),
(520, 'RESTORE_TNDE_26', 'Dinas Kebudayaan Dan Pariwisata Prov. Jatim', 1),
(521, 'RESTORE_TNDE_27', 'Dinas Pekerjaan Umum Bina Marga Provinsi Jawa Timur', 1),
(522, 'RESTORE_TNDE_28', 'RSUD dr. Soedono Madiun', 1),
(523, 'RESTORE_TNDE_29', 'Dinas Peternakan Provinsi Jawa Timur', 1),
(524, 'RESTORE_TNDE_30', 'Rumah Sakit Paru Manguharjo Provinsi Jawa Timur', 1),
(525, 'RESTORE_TNDE_31', 'Dinas Perkebunan Prov. Jatim', 1),
(526, 'RESTORE_TNDE_32', 'Bakorwil Pemerintahan dan Pembangunan III di Malang', 1),
(527, 'RESTORE_TNDE_33', 'Rumah Sakit Umum Daerah Karsa Husada Batu', 1),
(528, 'RESTORE_TNDE_34', 'Bakorwil Pemerintahan dan Pembangunan II Bojonegoro', 1),
(529, 'RESTORE_TNDE_35', 'Satuan Polisi Pamong Praja', 1),
(530, 'RESTORE_TNDE_36', 'Rumah Sakit Paru Jember', 1),
(531, 'RESTORE_TNDE_37', 'Rumah Sakit Umum Daerah Sumber Glagah', 1),
(532, 'RESTORE_TNDE_38', 'Dinas Pekerjaan Umum Sumber Daya Air Prov. Jatim', 1),
(533, 'RESTORE_TNDE_39', 'Badan Kesatuan Bangsa dan Politik', 1),
(534, 'RESTORE_TNDE_40', 'Badan Riset dan Inovasi Daerah', 1),
(535, 'RESTORE_TNDE_41', 'Badan Perencanaan Pembangunan Daerah', 1),
(536, 'RESTORE_TNDE_42', 'Bakorwil Pemerintahan dan Pembangunan IV di Pamekasan', 1),
(537, 'RESTORE_TNDE_43', 'Bakorwil Pemerintahan dan Pembangunan Provinsi Jawa Timur di Madiun', 1),
(538, 'RESTORE_TNDE_44', 'Badan Penanggulangan Bencana Daerah', 1),
(539, 'RESTORE_TNDE_45', 'Biro Organisasi', 1),
(540, 'RESTORE_TNDE_46', 'Bakorwil Pemerintahan dan Pembangunan V di Jember', 1),
(541, 'RESTORE_TNDE_47', 'Dinas Pemberdayaan Masyarakat Dan Desa Prov. Jatim', 1),
(542, 'RESTORE_TNDE_48', 'Badan Pengelola Keuangan dan Aset Daerah', 1),
(543, 'RESTORE_TNDE_49', 'Badan Pengembangan Sumber Daya Manusia', 1),
(544, 'RESTORE_TNDE_50', 'Biro Administrasi Pimpinan', 1),
(545, 'RESTORE_TNDE_51', 'Badan Pendapatan Daerah', 1),
(546, 'RESTORE_TNDE_52', 'Rumah Sakit Umum Daerah Mohammad Noer Pamekasan', 1),
(547, 'RESTORE_TNDE_53', 'Biro Pemerintahan dan Otonomi Daerah', 1),
(548, 'RESTORE_TNDE_54', 'Biro Pengadaan Barang/Jasa', 1),
(549, 'RESTORE_TNDE_55', 'Biro Administrasi Pembangunan', 1),
(550, 'RESTORE_TNDE_56', 'Badan Penghubung Daerah', 1),
(551, 'RESTORE_TNDE_57', 'Biro Hukum', 1),
(552, 'RESTORE_TNDE_58', 'RSUD dr. Saiful Anwar Malang', 1),
(553, 'RESTORE_TNDE_59', 'Dinas Perindustrian Dan Perdagangan Provinsi Jawa Timur', 1),
(554, 'RESTORE_TNDE_60', 'Dinas Pendidikan Provinsi Jawa Timur', 1),
(555, 'RESTORE_TNDE_61', 'Dinas Perpustakaan Dan Kearsipan Prov. Jatim', 1),
(556, 'RESTORE_TNDE_62', 'Sekretariat Dewan Perwakilan Rakyat Daerah', 1),
(557, 'RESTORE_TNDE_63', 'Rumah Sakit Umum Daerah Dungus Madiun', 1),
(558, 'RESTORE_TNDE_64', 'Biro Perekonomian', 1),
(559, 'RESTORE_TNDE_65', 'Biro Kesejahteraan Rakyat', 1);

-- --------------------------------------------------------

--
-- Table structure for table `password_reset_token`
--

CREATE TABLE `password_reset_token` (
  `id` bigint(20) NOT NULL,
  `created_at` datetime(6) NOT NULL,
  `expired_at` datetime(6) NOT NULL,
  `token` varchar(64) NOT NULL,
  `used` bit(1) NOT NULL,
  `pengguna_id` bigint(20) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- --------------------------------------------------------

--
-- Table structure for table `pengguna`
--

CREATE TABLE `pengguna` (
  `id` bigint(20) NOT NULL,
  `aktif` tinyint(1) NOT NULL DEFAULT 1,
  `email` varchar(255) DEFAULT NULL,
  `nama` varchar(255) NOT NULL,
  `password` varchar(255) NOT NULL,
  `role` enum('ADMIN','USER') NOT NULL,
  `username` varchar(255) NOT NULL,
  `opd_id` bigint(20) DEFAULT NULL,
  `kode_instansi` varchar(50) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Dumping data for table `pengguna`
--

INSERT INTO `pengguna` (`id`, `aktif`, `email`, `nama`, `password`, `role`, `username`, `opd_id`, `kode_instansi`) VALUES
(1, 1, 'admin@sitandi.local', 'Administrator TU', '$2a$10$3dJo0KeQtEFpGiy30P4XquLmTm5hJX5qp6a.YbeTd3NJxiZkA3ZEi', 'ADMIN', 'admin', NULL, NULL),
(8, 1, NULL, 'Development', '$2a$10$MKISEWzRTS0OvjbxoZirK.wHVQ9PwF4LM6t8PAZAnLHZloN3idbVG', 'USER', 'kadistest', NULL, NULL),
(11, 1, 'diskominfojatim@gmail.com', 'HARSANTO, S.T', '$2a$10$2.Ycl2FcKaGwmQA0V3HNsetnhRoEyCHc6vYFhl9ELQJdylIqXOjNm', 'USER', 'DiskominfoJatim', 497, '104');

-- --------------------------------------------------------

--
-- Table structure for table `penggunaan_tnde`
--

CREATE TABLE `penggunaan_tnde` (
  `id` bigint(20) NOT NULL,
  `opd_id` bigint(20) NOT NULL,
  `surat_masuk` int(11) NOT NULL DEFAULT 0,
  `surat_keluar` int(11) NOT NULL DEFAULT 0,
  `disposisi` int(11) NOT NULL DEFAULT 0,
  `tanggal_data` date NOT NULL,
  `triwulan` varchar(10) DEFAULT NULL,
  `tahun` int(11) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Dumping data for table `penggunaan_tnde`
--

INSERT INTO `penggunaan_tnde` (`id`, `opd_id`, `surat_masuk`, `surat_keluar`, `disposisi`, `tanggal_data`, `triwulan`, `tahun`) VALUES
(1, 495, 7487, 977, 8419, '2026-06-05', 'TW 2', 2026),
(2, 496, 2746, 146, 8911, '2026-06-05', 'TW 2', 2026),
(3, 497, 1833, 1271, 7555, '2026-06-05', 'TW 2', 2026),
(4, 498, 2292, 4, 5985, '2026-06-05', 'TW 2', 2026),
(5, 499, 2680, 92, 5400, '2026-06-05', 'TW 2', 2026),
(6, 500, 2505, 3, 5420, '2026-06-05', 'TW 2', 2026),
(7, 501, 3319, 2405, 1158, '2026-06-05', 'TW 2', 2026),
(8, 502, 2903, 2, 3032, '2026-06-05', 'TW 2', 2026),
(9, 503, 2405, 24, 3439, '2026-06-05', 'TW 2', 2026),
(10, 504, 1539, 974, 3283, '2026-06-05', 'TW 2', 2026),
(11, 505, 1606, 1, 3798, '2026-06-05', 'TW 2', 2026),
(12, 506, 1954, 281, 2950, '2026-06-05', 'TW 2', 2026),
(13, 507, 1764, 753, 2547, '2026-06-05', 'TW 2', 2026),
(14, 508, 1489, 50, 3438, '2026-06-05', 'TW 2', 2026),
(15, 509, 1074, 377, 3525, '2026-06-05', 'TW 2', 2026),
(16, 510, 795, 892, 2728, '2026-06-05', 'TW 2', 2026),
(17, 511, 2093, 2, 2037, '2026-06-05', 'TW 2', 2026),
(18, 512, 3834, 0, 0, '2026-06-05', 'TW 2', 2026),
(19, 513, 918, 52, 2690, '2026-06-05', 'TW 2', 2026),
(20, 514, 869, 1143, 1442, '2026-06-05', 'TW 2', 2026),
(21, 515, 884, 30, 2521, '2026-06-05', 'TW 2', 2026),
(22, 516, 1219, 395, 1782, '2026-06-05', 'TW 2', 2026),
(23, 517, 1377, 0, 2014, '2026-06-05', 'TW 2', 2026),
(24, 518, 907, 36, 2332, '2026-06-05', 'TW 2', 2026),
(25, 519, 855, 75, 2270, '2026-06-05', 'TW 2', 2026),
(26, 520, 1148, 454, 1457, '2026-06-05', 'TW 2', 2026),
(27, 521, 1391, 50, 1481, '2026-06-05', 'TW 2', 2026),
(28, 522, 1489, 0, 1364, '2026-06-05', 'TW 2', 2026),
(29, 523, 1156, 847, 821, '2026-06-05', 'TW 2', 2026),
(30, 524, 638, 30, 2032, '2026-06-05', 'TW 2', 2026),
(31, 525, 732, 468, 1490, '2026-06-05', 'TW 2', 2026),
(32, 526, 597, 7, 1832, '2026-06-05', 'TW 2', 2026),
(33, 527, 1208, 13, 1119, '2026-06-05', 'TW 2', 2026),
(34, 528, 548, 219, 1557, '2026-06-05', 'TW 2', 2026),
(35, 529, 808, 338, 1033, '2026-06-05', 'TW 2', 2026),
(36, 530, 557, 2, 1420, '2026-06-05', 'TW 2', 2026),
(37, 531, 455, 1, 1498, '2026-06-05', 'TW 2', 2026),
(38, 532, 1584, 8, 237, '2026-06-05', 'TW 2', 2026),
(39, 533, 855, 0, 939, '2026-06-05', 'TW 2', 2026),
(40, 534, 556, 38, 1132, '2026-06-05', 'TW 2', 2026),
(41, 535, 1134, 148, 351, '2026-06-05', 'TW 2', 2026),
(42, 536, 484, 95, 889, '2026-06-05', 'TW 2', 2026),
(43, 537, 560, 156, 680, '2026-06-05', 'TW 2', 2026),
(44, 538, 687, 0, 659, '2026-06-05', 'TW 2', 2026),
(45, 539, 775, 571, 0, '2026-06-05', 'TW 2', 2026),
(46, 540, 438, 118, 643, '2026-06-05', 'TW 2', 2026),
(47, 541, 653, 2, 541, '2026-06-05', 'TW 2', 2026),
(48, 542, 200, 765, 152, '2026-06-05', 'TW 2', 2026),
(49, 543, 381, 9, 677, '2026-06-05', 'TW 2', 2026),
(50, 544, 717, 9, 6, '2026-06-05', 'TW 2', 2026),
(51, 545, 354, 2, 268, '2026-06-05', 'TW 2', 2026),
(52, 546, 164, 52, 317, '2026-06-05', 'TW 2', 2026),
(53, 547, 531, 0, 0, '2026-06-05', 'TW 2', 2026),
(54, 548, 504, 0, 0, '2026-06-05', 'TW 2', 2026),
(55, 549, 472, 4, 0, '2026-06-05', 'TW 2', 2026),
(56, 550, 242, 31, 137, '2026-06-05', 'TW 2', 2026),
(57, 551, 320, 1, 18, '2026-06-05', 'TW 2', 2026),
(58, 552, 63, 154, 1, '2026-06-05', 'TW 2', 2026),
(59, 553, 71, 0, 99, '2026-06-05', 'TW 2', 2026),
(60, 554, 77, 0, 0, '2026-06-05', 'TW 2', 2026),
(61, 555, 71, 0, 0, '2026-06-05', 'TW 2', 2026),
(62, 556, 65, 1, 2, '2026-06-05', 'TW 2', 2026),
(63, 557, 55, 0, 0, '2026-06-05', 'TW 2', 2026),
(64, 558, 0, 0, 0, '2026-06-05', 'TW 2', 2026),
(65, 559, 0, 0, 0, '2026-06-05', 'TW 2', 2026);

-- --------------------------------------------------------

--
-- Table structure for table `wilayah`
--

CREATE TABLE `wilayah` (
  `id` bigint(20) NOT NULL,
  `nama` varchar(255) NOT NULL,
  `tipe` enum('KABUPATEN','KOTA','PROVINSI') NOT NULL,
  `parent_id` bigint(20) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Dumping data for table `wilayah`
--

INSERT INTO `wilayah` (`id`, `nama`, `tipe`, `parent_id`) VALUES
(1, 'Jawa Timur', 'PROVINSI', NULL),
(2, 'Kabupaten Bangkalan', 'KABUPATEN', 1),
(3, 'Kabupaten Banyuwangi', 'KABUPATEN', 1),
(4, 'Kabupaten Blitar', 'KABUPATEN', 1),
(5, 'Kabupaten Bojonegoro', 'KABUPATEN', 1),
(6, 'Kabupaten Bondowoso', 'KABUPATEN', 1),
(7, 'Kabupaten Gresik', 'KABUPATEN', 1),
(8, 'Kabupaten Jember', 'KABUPATEN', 1),
(9, 'Kabupaten Jombang', 'KABUPATEN', 1),
(10, 'Kabupaten Kediri', 'KABUPATEN', 1),
(11, 'Kabupaten Lamongan', 'KABUPATEN', 1),
(12, 'Kabupaten Lumajang', 'KABUPATEN', 1),
(13, 'Kabupaten Madiun', 'KABUPATEN', 1),
(14, 'Kabupaten Magetan', 'KABUPATEN', 1),
(15, 'Kabupaten Malang', 'KABUPATEN', 1),
(16, 'Kabupaten Mojokerto', 'KABUPATEN', 1),
(17, 'Kabupaten Nganjuk', 'KABUPATEN', 1),
(18, 'Kabupaten Ngawi', 'KABUPATEN', 1),
(19, 'Kabupaten Pacitan', 'KABUPATEN', 1),
(20, 'Kabupaten Pamekasan', 'KABUPATEN', 1),
(21, 'Kabupaten Pasuruan', 'KABUPATEN', 1),
(22, 'Kabupaten Ponorogo', 'KABUPATEN', 1),
(23, 'Kabupaten Probolinggo', 'KABUPATEN', 1),
(24, 'Kabupaten Sampang', 'KABUPATEN', 1),
(25, 'Kabupaten Sidoarjo', 'KABUPATEN', 1),
(26, 'Kabupaten Situbondo', 'KABUPATEN', 1),
(27, 'Kabupaten Sumenep', 'KABUPATEN', 1),
(28, 'Kabupaten Trenggalek', 'KABUPATEN', 1),
(29, 'Kabupaten Tuban', 'KABUPATEN', 1),
(30, 'Kabupaten Tulungagung', 'KABUPATEN', 1),
(31, 'Kota Batu', 'KOTA', 1),
(32, 'Kota Blitar', 'KOTA', 1),
(33, 'Kota Kediri', 'KOTA', 1),
(34, 'Kota Madiun', 'KOTA', 1),
(35, 'Kota Malang', 'KOTA', 1),
(36, 'Kota Mojokerto', 'KOTA', 1),
(37, 'Kota Pasuruan', 'KOTA', 1),
(38, 'Kota Probolinggo', 'KOTA', 1),
(39, 'Kota Surabaya', 'KOTA', 1);

--
-- Indexes for dumped tables
--

--
-- Indexes for table `activity_log`
--
ALTER TABLE `activity_log`
  ADD PRIMARY KEY (`id`),
  ADD KEY `FKjus501mjheqtb2v14tan6hbdm` (`pengguna_id`);

--
-- Indexes for table `bidang`
--
ALTER TABLE `bidang`
  ADD PRIMARY KEY (`id`),
  ADD KEY `FKq2scbbadu2o5r7ebm8ulkb6fu` (`opd_id`);

--
-- Indexes for table `jabatan_struktur`
--
ALTER TABLE `jabatan_struktur`
  ADD PRIMARY KEY (`id`),
  ADD KEY `FKqssvk078ivfibu75o2fix29jf` (`bidang_id`);

--
-- Indexes for table `opd`
--
ALTER TABLE `opd`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `UKsijlch9bncjhx0yjmw8dv9wb6` (`kode_opd`),
  ADD KEY `FKfw1anxx4oefgve8q2u2bluh62` (`wilayah_id`);

--
-- Indexes for table `password_reset_token`
--
ALTER TABLE `password_reset_token`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `UKg0guo4k8krgpwuagos61oc06j` (`token`),
  ADD KEY `FKcfsh78bicusq279niei0l0224` (`pengguna_id`);

--
-- Indexes for table `pengguna`
--
ALTER TABLE `pengguna`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `UK58qkm9mhgl2dp72xniogakhxf` (`username`),
  ADD KEY `FK1bsc8hvyxpgq44srvjxwjiese` (`opd_id`);

--
-- Indexes for table `penggunaan_tnde`
--
ALTER TABLE `penggunaan_tnde`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `uk_penggunaan_tnde_opd` (`opd_id`);

--
-- Indexes for table `wilayah`
--
ALTER TABLE `wilayah`
  ADD PRIMARY KEY (`id`),
  ADD KEY `FKk9v5no4glt79d04d94ibe6r06` (`parent_id`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `activity_log`
--
ALTER TABLE `activity_log`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=84;

--
-- AUTO_INCREMENT for table `bidang`
--
ALTER TABLE `bidang`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2015;

--
-- AUTO_INCREMENT for table `jabatan_struktur`
--
ALTER TABLE `jabatan_struktur`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=10071;

--
-- AUTO_INCREMENT for table `opd`
--
ALTER TABLE `opd`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=560;

--
-- AUTO_INCREMENT for table `password_reset_token`
--
ALTER TABLE `password_reset_token`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;

--
-- AUTO_INCREMENT for table `pengguna`
--
ALTER TABLE `pengguna`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=19;

--
-- AUTO_INCREMENT for table `penggunaan_tnde`
--
ALTER TABLE `penggunaan_tnde`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=69;

--
-- AUTO_INCREMENT for table `wilayah`
--
ALTER TABLE `wilayah`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=40;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `activity_log`
--
ALTER TABLE `activity_log`
  ADD CONSTRAINT `FKjus501mjheqtb2v14tan6hbdm` FOREIGN KEY (`pengguna_id`) REFERENCES `pengguna` (`id`);

--
-- Constraints for table `bidang`
--
ALTER TABLE `bidang`
  ADD CONSTRAINT `FKq2scbbadu2o5r7ebm8ulkb6fu` FOREIGN KEY (`opd_id`) REFERENCES `opd` (`id`);

--
-- Constraints for table `jabatan_struktur`
--
ALTER TABLE `jabatan_struktur`
  ADD CONSTRAINT `FKqssvk078ivfibu75o2fix29jf` FOREIGN KEY (`bidang_id`) REFERENCES `bidang` (`id`);

--
-- Constraints for table `opd`
--
ALTER TABLE `opd`
  ADD CONSTRAINT `FKfw1anxx4oefgve8q2u2bluh62` FOREIGN KEY (`wilayah_id`) REFERENCES `wilayah` (`id`);

--
-- Constraints for table `password_reset_token`
--
ALTER TABLE `password_reset_token`
  ADD CONSTRAINT `FKcfsh78bicusq279niei0l0224` FOREIGN KEY (`pengguna_id`) REFERENCES `pengguna` (`id`);

--
-- Constraints for table `pengguna`
--
ALTER TABLE `pengguna`
  ADD CONSTRAINT `FK1bsc8hvyxpgq44srvjxwjiese` FOREIGN KEY (`opd_id`) REFERENCES `opd` (`id`);

--
-- Constraints for table `penggunaan_tnde`
--
ALTER TABLE `penggunaan_tnde`
  ADD CONSTRAINT `fk_penggunaan_tnde_opd` FOREIGN KEY (`opd_id`) REFERENCES `opd` (`id`);

--
-- Constraints for table `wilayah`
--
ALTER TABLE `wilayah`
  ADD CONSTRAINT `FKk9v5no4glt79d04d94ibe6r06` FOREIGN KEY (`parent_id`) REFERENCES `wilayah` (`id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
