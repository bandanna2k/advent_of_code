use std::fs;
use std::collections::HashMap;

#[derive(Debug)]
#[derive(Clone)]
pub struct Record {
    pub id: i32,
    pub count: i64,
}

fn main() {
    // Read file + add to list
    let contents: String = fs::read_to_string("part1.txt").expect("Should have been able to read the file");
//    let contents: String = fs::read_to_string("example1.txt").expect("Should have been able to read the file");
    let lines = contents.split('\n');

    // Populate list
    let mut id_to_record: HashMap<i32, Record> = HashMap::new();
    for line in lines {
        let line_id: i32 = line.parse::<i32>().unwrap();

        let record = id_to_record
            .entry(line_id)
            .or_insert(Record {
                id: line_id,
                count: 0 });
        record.count += 1;
    }

    for (_, v) in &id_to_record {
        println!("{:?}", v);
    }
    println!();

    // Map to list
    let mut records: Vec<Record> = id_to_record.values().cloned().collect();

    // Sort map by count
    records.sort_by_key(|r| r.count);
    for record in &records {
        println!("{:?}", record);
    }
    println!();

    println!("Answer: {}", records[0].id * records[1].id * records[2].id);
}
