const medicines = [
    { id: 1, name: "Paracetamol 500mg", category: "Pain Relief", price: 45, discount: 10, rating: 4.5, image: "https://images.unsplash.com/photo-1586015555751-63bb77f4322a?auto=format&fit=crop&w=600&q=80" },
    { id: 2, name: "Ibuprofen Tablets", category: "Pain Relief", price: 75, discount: 12, rating: 4.3, image: "https://images.unsplash.com/photo-1577401239170-897942555fb3?auto=format&fit=crop&w=600&q=80" },
    { id: 3, name: "Vitamin C Tablets", category: "Vitamins", price: 199, discount: 20, rating: 4.7, image: "https://images.unsplash.com/photo-1607619056574-7b8d3ee536b2?auto=format&fit=crop&w=600&q=80" },
    { id: 4, name: "Multivitamin Capsules", category: "Vitamins", price: 299, discount: 15, rating: 4.4, image: "https://images.unsplash.com/photo-1611242320536-f12d3541249b?auto=format&fit=crop&w=600&q=80" },
    { id: 5, name: "Diabetes Care Strips", category: "Diabetes", price: 499, discount: 8, rating: 4.6, image: "https://images.unsplash.com/photo-1584362917165-526a968579e8?auto=format&fit=crop&w=600&q=80" },
    { id: 6, name: "Antacid Syrup", category: "Digestive", price: 110, discount: 10, rating: 4.2, image: "https://images.unsplash.com/photo-1584308666744-24d5c474f2ae?auto=format&fit=crop&w=600&q=80" },
    { id: 7, name: "Probiotic Capsules", category: "Digestive", price: 260, discount: 18, rating: 4.1, image: "https://images.unsplash.com/photo-1607619056574-7b8d3ee536b2?auto=format&fit=crop&w=600&q=80" },
    { id: 8, name: "Skin Repair Cream", category: "Skin Care", price: 220, discount: 14, rating: 4.4, image: "https://images.unsplash.com/photo-1612817288484-6f916006741a?auto=format&fit=crop&w=600&q=80" },
    { id: 9, name: "Face Wash Gel", category: "Skin Care", price: 180, discount: 10, rating: 4.0, image: "https://images.unsplash.com/photo-1612538498456-e861df91d4d0?auto=format&fit=crop&w=600&q=80" },
    { id: 10, name: "Protein Nutrition Drink", category: "Wellness", price: 650, discount: 22, rating: 4.8, image: "https://images.unsplash.com/photo-1622484212850-eb596d769edc?auto=format&fit=crop&w=600&q=80" },
    { id: 11, name: "Immunity Booster Syrup", category: "Wellness", price: 340, discount: 16, rating: 4.5, image: "https://images.unsplash.com/photo-1587854692152-cbe660dbde88?auto=format&fit=crop&w=600&q=80" },
    { id: 12, name: "Cough Relief Syrup", category: "Pain Relief", price: 130, discount: 9, rating: 4.2, image: "https://images.unsplash.com/photo-1583947581924-860bda6a26df?auto=format&fit=crop&w=600&q=80" }
];

const labTests = [
    { id: 101, name: "Complete Blood Count (CBC)", price: 399, reportTime: "24 hrs" },
    { id: 102, name: "Full Body Checkup", price: 1499, reportTime: "48 hrs" },
    { id: 103, name: "Diabetes Profile", price: 799, reportTime: "24 hrs" },
    { id: 104, name: "Thyroid Profile", price: 599, reportTime: "24 hrs" },
    { id: 105, name: "Liver Function Test", price: 699, reportTime: "36 hrs" },
    { id: 106, name: "Vitamin D & B12", price: 999, reportTime: "48 hrs" }
];

const CART_KEY = "healthnest_cart";